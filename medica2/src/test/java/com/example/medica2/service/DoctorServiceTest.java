package com.example.medica2.service;

import com.example.medica2.model.Doctor;
import com.example.medica2.repository.DoctorRepository;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DoctorServiceTest {

  @Test
  void crear_listar_obtener_ok() throws Exception {
    var repo = mock(DoctorRepository.class);

    var service = new DoctoServiceImpl(); // nombre real de tu clase
    try {
      var f = DoctoServiceImpl.class.getDeclaredField("doctorRepository");
      f.setAccessible(true);
      f.set(service, repo);
    } catch (NoSuchFieldException ignored) {}

    var entrada = new Doctor();
    entrada.setNombre_completo_doctor("Sofia Andrea Alarcon Perez");

    var guardado = new Doctor();
    guardado.setId_doctor(1L);
    guardado.setNombre_completo_doctor("Sofia Andrea Alarcon Perez");

    when(repo.save(entrada)).thenReturn(guardado);
    when(repo.findById(1L)).thenReturn(Optional.of(guardado));
    when(repo.findAll()).thenReturn(List.of(guardado));

    var creado = service.addDoctor(entrada);
    assertEquals(1L, creado.getId_doctor());

    var lista = service.getAllDoctors();
    assertEquals(1, lista.size());

    var opt = service.getDoctorById(1L);
    assertTrue(opt.isPresent());
    assertEquals("Dra. Smith", opt.get().getNombre_completo_doctor());
  }

  @Test
  void eliminar_ok() throws Exception {
    var repo = mock(DoctorRepository.class);
    var service = new DoctoServiceImpl();
    try {
      var f = DoctoServiceImpl.class.getDeclaredField("DoctorRepository");
      f.setAccessible(true);
      f.set(service, repo);
    } catch (NoSuchFieldException ignored) {}

    doNothing().when(repo).deleteById(1L);
    service.deleteDoctor(1L);
    verify(repo, times(1)).deleteById(1L);
  }
}
