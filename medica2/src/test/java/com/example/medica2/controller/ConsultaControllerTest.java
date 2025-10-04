package com.example.medica2.controller;

import com.example.medica2.hateoas.ConsultaModelAssembler;
import com.example.medica2.model.Consulta;
import com.example.medica2.service.ConsultaService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.hateoas.MediaTypes;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ConsultaController.class)
class ConsultaControllerTest {

  @Autowired private MockMvc mvc;

  @MockBean private ConsultaService service;
  @MockBean private ConsultaModelAssembler assembler;

  @Test
  void listar_devuelve_hal() throws Exception {
    var c1 = new Consulta(); c1.setId_consulta(1L); c1.setFecha_consulta(new Date());
    var c2 = new Consulta(); c2.setId_consulta(2L); c2.setFecha_consulta(new Date());
    when(service.getAllConsultas()).thenReturn(List.of(c1, c2));

    mvc.perform(get("/consulta"))
       .andExpect(status().isOk())
       .andExpect(content().contentTypeCompatibleWith(MediaTypes.HAL_JSON));
  }

  @Test
  void get_por_id_200() throws Exception {
    var c = new Consulta(); c.setId_consulta(1L); c.setFecha_consulta(new Date());
    when(service.getConsultaById(1L)).thenReturn(Optional.of(c));

    mvc.perform(get("/consulta/1"))
       .andExpect(status().isOk());
  }
}
