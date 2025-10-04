package com.example.mascotas2.controller;

import com.example.mascotas2.hateoas.ProductoModelAssembler;
import com.example.mascotas2.model.Producto;
import com.example.mascotas2.service.ProductoService;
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

@WebMvcTest(ProductoController.class)
class ProductoControllerTest {

  @Autowired
  private MockMvc mvc;

  @MockBean
  private ProductoService productoService;

  @MockBean
  private ProductoModelAssembler assembler;

  @Test
  void listar_devuelve_hal() throws Exception {
    var p1 = new Producto(); p1.setId_producto(3L); p1.setNombre_producto("Bravecto");
    var p2 = new Producto(); p2.setId_producto(2L); p2.setNombre_producto("Shampoo para perros");

    when(productoService.getAllProductos()).thenReturn(List.of(p1, p2));

    mvc.perform(get("/producto"))
       .andExpect(status().isOk())
       .andExpect(content().contentTypeCompatibleWith(MediaTypes.HAL_JSON));
  }

  @Test
  void get_por_id_200() throws Exception {
    var p = new Producto(); p.setId_producto(2L); p.setNombre_producto("Shampoo para perros");
    when(productoService.getProductoById(1L)).thenReturn(Optional.of(p));

    mvc.perform(get("/producto/2"))
       .andExpect(status().isOk());
  }
}
