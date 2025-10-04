package com.example.medica2.controller;

import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.medica2.hateoas.ConsultaModelAssembler;
import com.example.medica2.model.Consulta;
import com.example.medica2.service.ConsultaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/consulta")
@Tag(name = "Consulta", description = "Gestión de consultas (HATEOAS)")
public class ConsultaController {
    @Autowired
    private ConsultaService consultaService;
    private final ConsultaModelAssembler assembler;

  public ConsultaController(ConsultaService service, ConsultaModelAssembler assembler) {
    this.consultaService = service;
    this.assembler = assembler;
  }

    @GetMapping
  @Operation(summary = "Listar consultas")
  public CollectionModel<EntityModel<Consulta>> listar() {
    var models = consultaService.getAllConsultas().stream()
        .map(assembler::toModel)
        .collect(Collectors.toList());

    // collection: linkTo(ConsultaController.class).withSelfRel()
    return CollectionModel.of(models, linkTo(ConsultaController.class).withSelfRel());
  }

  @GetMapping("/{id}")
  @Operation(summary = "Obtener consulta por id")
  public EntityModel<Consulta> porId(@PathVariable Long id) {
    var c = consultaService.getConsultaById(id)
        .orElseThrow(() -> new RuntimeException("Consulta no encontrada: " + id));

    // self: linkTo(ConsultaController.class).slash(c.getId_consulta()).withSelfRel()
    return assembler.toModel(c);
  }

  @PostMapping
  @Operation(summary = "Crear consulta")
  public ResponseEntity<EntityModel<Consulta>> crear(@RequestBody Consulta c) {
    var guardada = consultaService.addConsulta(c);
    var model = assembler.toModel(guardada);
    URI location = linkTo(ConsultaController.class).slash(guardada.getId_consulta()).toUri();
    return ResponseEntity.created(location).body(model);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Actualizar consulta")
  public EntityModel<Consulta> actualizar(@PathVariable Long id, @RequestBody Consulta c) {
    var actualizada = consultaService.updateConsulta(id, c);
    return assembler.toModel(actualizada);
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Eliminar consulta")
  public ResponseEntity<Void> eliminar(@PathVariable Long id) {
    consultaService.deleteConsulta(id);
    return ResponseEntity.noContent().build();
  }
    
}
