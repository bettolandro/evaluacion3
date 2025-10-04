package com.example.medica2.controller;

import com.example.medica2.hateoas.PacienteModelAssembler;
import com.example.medica2.model.Paciente;
import com.example.medica2.service.PacienteService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.hateoas.MediaTypes;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PacienteController.class)
class PacienteControllerTest {

  @Autowired private MockMvc mvc;

  @MockBean private PacienteService service;
  @MockBean private PacienteModelAssembler assembler;

  @Test
  void listar_devuelve_hal() throws Exception {
    var p1 = new Paciente(); p1.setId_paciente(1L); p1.setNombre_completo("Alberto Javier Diaz Espinoza");
    var p2 = new Paciente(); p2.setId_paciente(2L); p2.setNombre_completo("Maria del Carmen Espinoza Maulen");
    when(service.getAllPacientes()).thenReturn(List.of(p1, p2));

    mvc.perform(get("/paciente"))
       .andExpect(status().isOk())
       .andExpect(content().contentTypeCompatibleWith(MediaTypes.HAL_JSON));
  }

  @Test
  void get_por_id_200() throws Exception {
    var p = new Paciente(); p.setId_paciente(1L); p.setNombre_completo("Alberto Javier Diaz Espinoza");
    when(service.getPacienteById(1L)).thenReturn(Optional.of(p));
    mvc.perform(get("/paciente/1"))
       .andExpect(status().isOk());
  }
}
