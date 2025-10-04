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

import com.example.medica2.hateoas.DoctorModelAssembler;
import com.example.medica2.model.Doctor;
import com.example.medica2.service.DoctorService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/doctor")
@Tag(name = "Doctor", description = "Gestión de doctores (HATEOAS)")
public class DoctorController {
    @Autowired
    private DoctorService doctorService;
    private final DoctorModelAssembler assembler;

  public DoctorController(DoctorService service, DoctorModelAssembler assembler) {
    this.doctorService = service;
    this.assembler = assembler;
  }

    @GetMapping
  @Operation(summary = "Listar doctores")
  public CollectionModel<EntityModel<Doctor>> listar() {
    var models = doctorService.getAllDoctors().stream()
        .map(assembler::toModel)
        .collect(Collectors.toList());

    // collection: linkTo(DoctorController.class).withSelfRel()
    return CollectionModel.of(models, linkTo(DoctorController.class).withSelfRel());
  }

  @GetMapping("/{id}")
  @Operation(summary = "Obtener doctor por id")
  public EntityModel<Doctor> porId(@PathVariable Long id) {
    var doc = doctorService.getDoctorById(id)
        .orElseThrow(() -> new RuntimeException("Doctor no encontrado: " + id));

    // self: linkTo(DoctorController.class).slash(d.getId_doctor()).withSelfRel()
    return assembler.toModel(doc);
  }

  @PostMapping
  @Operation(summary = "Crear doctor")
  public ResponseEntity<EntityModel<Doctor>> crear(@RequestBody Doctor d) {
    var guardado = doctorService.addDoctor(d);
    var model = assembler.toModel(guardado);
    URI location = linkTo(DoctorController.class).slash(guardado.getId_doctor()).toUri();
    return ResponseEntity.created(location).body(model);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Actualizar doctor")
  public EntityModel<Doctor> actualizar(@PathVariable Long id, @RequestBody Doctor d) {
    var actualizado = doctorService.updateDoctor(id, d);
    return assembler.toModel(actualizado);
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Eliminar doctor")
  public ResponseEntity<Void> eliminar(@PathVariable Long id) {
    doctorService.deleteDoctor(id);
    return ResponseEntity.noContent().build();
  }
}
