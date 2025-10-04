package com.example.mascotas2.service;

import com.example.mascotas2.model.Producto;
import com.example.mascotas2.repository.ProductoRepository;
import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProductoServiceTest {

  @Test
  void crear_y_obtener_ok() {
    var repo = mock(ProductoRepository.class);
    var service = new ProductoServiceImpl();
    
    try {
      var field = ProductoServiceImpl.class.getDeclaredField("productoRepository");
      field.setAccessible(true);
      field.set(service, repo);
    } catch (Exception ignored) {}

    var entrada = new Producto();
    entrada.setNombre_producto("Collar");
    var guardado = new Producto();
    guardado.setId_producto(1L);
    guardado.setNombre_producto("Collar");

    when(repo.save(entrada)).thenReturn(guardado);
    when(repo.findById(1L)).thenReturn(Optional.of(guardado));
    when(repo.findAll()).thenReturn(List.of(guardado));

    var creado = service.addProducto(entrada);
    assertEquals(1L, creado.getId_producto());

    var listado = service.getAllProductos();
    assertEquals(1, listado.size());

    var byId = service.getProductoById(1L);
    assertTrue(byId.isPresent());
    assertEquals("Collar", byId.get().getNombre_producto());
  }
}
