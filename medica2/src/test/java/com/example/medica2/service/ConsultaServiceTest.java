package com.example.medica2.service;

import com.example.medica2.model.Consulta;
import com.example.medica2.repository.ConsultaRepository;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ConsultaServiceTest {

  @Test
  void crear_listar_obtener_ok() throws Exception {
    var repo = mock(ConsultaRepository.class);

    var service = new ConsultaServiceImpl();
    try {
      var f = ConsultaServiceImpl.class.getDeclaredField("ConsultaRepository");
      f.setAccessible(true);
      f.set(service, repo);
    } catch (NoSuchFieldException ignored) {}

    var entrada = new Consulta();
    entrada.setFecha_consulta(new Date());

    var guardada = new Consulta();
    guardada.setId_consulta(1L);
    guardada.setFecha_consulta(entrada.getFecha_consulta());

    when(repo.save(entrada)).thenReturn(guardada);
    when(repo.findById(1L)).thenReturn(Optional.of(guardada));
    when(repo.findAll()).thenReturn(List.of(guardada));

    var creada = service.addConsulta(entrada);
    assertEquals(1L, creada.getId_consulta());

    var lista = service.getAllConsultas();
    assertEquals(1, lista.size());

    var opt = service.getConsultaById(1L);
    assertTrue(opt.isPresent());
    assertNotNull(opt.get().getFecha_consulta());
  }

  @Test
  void eliminar_ok() throws Exception {
    var repo = mock(ConsultaRepository.class);
    var service = new ConsultaServiceImpl();
    try {
      var f = ConsultaServiceImpl.class.getDeclaredField("ConsultaRepository");
      f.setAccessible(true);
      f.set(service, repo);
    } catch (NoSuchFieldException ignored) {}

    doNothing().when(repo).deleteById(1L);
    service.deleteConsulta(1L);
    verify(repo, times(1)).deleteById(1L);
  }
}
