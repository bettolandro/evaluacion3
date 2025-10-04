package com.example.medica2.service;

import com.example.medica2.model.Paciente;
import com.example.medica2.repository.PacienteRepository;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PacienteServiceTest {

  @Test
  void crear_listar_obtener_ok() throws Exception {
    var repo = mock(PacienteRepository.class);

    // Si tu impl recibe repo por constructor, usa: var service = new PacienteServicelmpl(repo);
    var service = new PacienteServicelmpl();
    try {
      var f = PacienteServicelmpl.class.getDeclaredField("pacienteRepository");
      f.setAccessible(true);
      f.set(service, repo);
    } catch (NoSuchFieldException ignored) {}

    var entrada = new Paciente();
    entrada.setNombre_completo("Alberto Javier Diaz Espinoza");

    var guardado = new Paciente();
    guardado.setId_paciente(1L);
    guardado.setNombre_completo("Alberto Javier Diaz Espinoza");

    when(repo.save(entrada)).thenReturn(guardado);
    when(repo.findById(1L)).thenReturn(Optional.of(guardado));
    when(repo.findAll()).thenReturn(List.of(guardado));

    var creado = service.addPaciente(entrada);
    assertEquals(1L, creado.getId_paciente());

    var lista = service.getAllPacientes();
    assertEquals(1, lista.size());

    var opt = service.getPacienteById(1L);
    assertTrue(opt.isPresent());
    assertEquals("Alberto Javier Diaz Espinoza", opt.get().getNombre_completo());
  }

  @Test
  void eliminar_ok() throws Exception {
    var repo = mock(PacienteRepository.class);
    var service = new PacienteServicelmpl();
    try {
      var f = PacienteServicelmpl.class.getDeclaredField("PacienteRepository");
      f.setAccessible(true);
      f.set(service, repo);
    } catch (NoSuchFieldException ignored) {}

    doNothing().when(repo).deleteById(1L);
    service.deletePaciente(1L);
    verify(repo, times(1)).deleteById(1L);
  }
}
