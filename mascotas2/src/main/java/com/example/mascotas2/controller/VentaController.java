package com.example.mascotas2.controller;

import com.example.mascotas2.hateoas.VentaModelAssembler;
import com.example.mascotas2.model.Venta;
import com.example.mascotas2.service.VentaService;
import io.swagger.v3.oas.annotations.Operation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.LocalDate;
import java.util.Map;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/venta")
public class VentaController {
    @Autowired
    private VentaService ventaService;
    private final VentaModelAssembler assembler;

  public VentaController(VentaService service, VentaModelAssembler assembler) {
    this.ventaService = service;
    this.assembler = assembler;
  }


    @GetMapping
  @Operation(summary = "Listar ventas")
  public CollectionModel<EntityModel<Venta>> getAllVentas() {
    var models = ventaService.getAllVentas().stream()
        .map(assembler::toModel)
        .collect(Collectors.toList());
    return CollectionModel.of(models,
        linkTo(methodOn(VentaController.class).getAllVentas()).withSelfRel());
  }

  @GetMapping("/{id}")
  @Operation(summary = "Obtener venta por id")
  public EntityModel<Venta> getVentaById(@PathVariable Long id) {
    var venta = ventaService.getVentaById(id)
        .orElseThrow(() -> new RuntimeException("Venta no encontrada: " + id));
    return assembler.toModel(venta);
  }

  @PostMapping
  @Operation(summary = "Crear venta")
  public ResponseEntity<EntityModel<Venta>> addVenta(@RequestBody Venta v) {
    var guardada = ventaService.addVenta(v);
    var model = assembler.toModel(guardada);
    URI location = linkTo(methodOn(VentaController.class).getVentaById(guardada.getId_venta())).toUri();
    return ResponseEntity.created(location).body(model);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Actualizar venta")
  public EntityModel<Venta> updateVenta(@PathVariable Long id, @RequestBody Venta v) {
    var actualizada = ventaService.updateVenta(id, v);
    return assembler.toModel(actualizada);
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Eliminar venta")
  public ResponseEntity<Void> deleteVenta(@PathVariable Long id) {
    ventaService.deleteVenta(id);
    return ResponseEntity.noContent().build();
  }

    @GetMapping("/ventas/dia")
    public Map<LocalDate, Integer> getVentasPorDia() {
        return ventaService.getVentasPorDia();
    }

    @GetMapping("/ventas/mes")
    public Map<String, Integer> getVentasPorMes() {
        return ventaService.getVentasPorMes();
    }

    @GetMapping("/ventas/anio")
    public Map<Integer, Integer> getVentasPorAnio() {
        return ventaService.getVentasPorAnio();
    }
}
