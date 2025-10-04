package com.example.medica2.controller;

import com.example.medica2.hateoas.DoctorModelAssembler;
import com.example.medica2.model.Doctor;
import com.example.medica2.service.DoctorService;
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

@WebMvcTest(DoctorController.class)
class DoctorControllerTest {

  @Autowired private MockMvc mvc;

  @MockBean private DoctorService service;
  @MockBean private DoctorModelAssembler assembler;

  @Test
  void listar_devuelve_hal() throws Exception {
    var d1 = new Doctor(); d1.setId_doctor(1L); d1.setNombre_completo_doctor("Sofia Andrea Alarcon Perez");
    var d2 = new Doctor(); d2.setId_doctor(2L); d2.setNombre_completo_doctor("Constanza Andrea Gatica Saenz");
    when(service.getAllDoctors()).thenReturn(List.of(d1, d2));

    mvc.perform(get("/doctor"))
       .andExpect(status().isOk())
       .andExpect(content().contentTypeCompatibleWith(MediaTypes.HAL_JSON));
  }

  @Test
  void get_por_id_200() throws Exception {
    var d = new Doctor(); d.setId_doctor(1L); d.setNombre_completo_doctor("Sofia Andrea Alarcon Perez");
    when(service.getDoctorById(1L)).thenReturn(Optional.of(d));

    mvc.perform(get("/doctor/1"))
       .andExpect(status().isOk());
  }
}
