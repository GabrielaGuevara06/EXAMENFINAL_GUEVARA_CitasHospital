package com.hospital.service;

import com.hospital.exception.ResourceNotFoundException;
import com.hospital.model.Doctor;
import com.hospital.repository.DoctorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DoctorServiceTest {

    @Mock
    private DoctorRepository doctorRepo;

    @InjectMocks
    private DoctorServiceImpl doctorService;

    private Doctor doctor1;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        doctor1 = new Doctor();
        doctor1.setId(1L);
        doctor1.setNombre("Dr. Juan");
        doctor1.setEspecialidad("Cardiología");
        doctor1.setCorreo("juan@hospital.com");
        doctor1.setTelefono("987654321");
        doctor1.setActivo(true);
    }

    @Test
    void testObtenerTodos() {
        when(doctorRepo.findAll()).thenReturn(List.of(doctor1));
        List<Doctor> resultado = doctorService.obtenerTodos();
        assertEquals(1, resultado.size());
        verify(doctorRepo, times(1)).findAll();
    }

    @Test
    void testObtenerPorId_Existente() {
        when(doctorRepo.findById(1L)).thenReturn(Optional.of(doctor1));
        Optional<Doctor> resultado = doctorService.obtenerPorId(1L);
        assertTrue(resultado.isPresent());
        assertEquals("Dr. Juan", resultado.get().getNombre());
    }

    @Test
    void testObtenerPorId_NoExistente() {
        when(doctorRepo.findById(2L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> {
            doctorService.obtenerPorId(2L).orElseThrow(() -> new ResourceNotFoundException("Doctor no encontrado"));
        });
    }

    @Test
    void testGuardar() {
        when(doctorRepo.save(any(Doctor.class))).thenReturn(doctor1);
        Doctor creado = doctorService.guardar(doctor1);
        assertEquals("Dr. Juan", creado.getNombre());
        verify(doctorRepo, times(1)).save(doctor1);
    }

    @Test
    void testActualizar() {
        Doctor actualizado = new Doctor();
        actualizado.setNombre("Dr. Pedro");
        actualizado.setEspecialidad("Neurología");
        actualizado.setCorreo("pedro@hospital.com");
        actualizado.setTelefono("912345678");
        actualizado.setActivo(true);

        when(doctorRepo.findById(1L)).thenReturn(Optional.of(doctor1));
        when(doctorRepo.save(any(Doctor.class))).thenReturn(actualizado);

        Doctor res = doctorService.actualizar(1L, actualizado);
        assertEquals("Dr. Pedro", res.getNombre());
        assertEquals("Neurología", res.getEspecialidad());
        verify(doctorRepo, times(1)).findById(1L);
        verify(doctorRepo, times(1)).save(doctor1);
    }

    @Test
    void testEliminar() {
        when(doctorRepo.findById(1L)).thenReturn(Optional.of(doctor1));
        doctorService.eliminar(1L);
        verify(doctorRepo, times(1)).delete(doctor1);
    }
}
