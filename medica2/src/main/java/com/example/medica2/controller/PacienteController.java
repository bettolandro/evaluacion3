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

import com.example.medica2.hateoas.PacienteModelAssembler;
import com.example.medica2.model.Paciente;
import com.example.medica2.service.PacienteService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/paciente")
@Tag(name = "Paciente", description = "Gestión de pacientes (HATEOAS)")
public class PacienteController {
    @Autowired
    private PacienteService pacienteService;
    private final PacienteModelAssembler assembler;

    public PacienteController(PacienteService service, PacienteModelAssembler assembler) {
        this.pacienteService = service;
        this.assembler = assembler;
    }

    @GetMapping
    @Operation(summary = "Listar pacientes")
    public CollectionModel<EntityModel<Paciente>> listar() {
        var models = pacienteService.getAllPacientes().stream()
                .map(assembler::toModel)
                .collect(Collectors.toList());
        return CollectionModel.of(models, linkTo(PacienteController.class).withSelfRel());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener paciente por id")
    public EntityModel<Paciente> porId(@PathVariable Long id) {
        var pac = pacienteService.getPacienteById(id)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado: " + id));
        return assembler.toModel(pac);
    }

    @PostMapping
    @Operation(summary = "Crear paciente")
    public ResponseEntity<EntityModel<Paciente>> crear(@RequestBody Paciente p) {
        var guardado = pacienteService.addPaciente(p);
        var model = assembler.toModel(guardado);
        URI location = linkTo(PacienteController.class).slash(guardado.getId_paciente()).toUri();
        return ResponseEntity.created(location).body(model);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar paciente")
    public EntityModel<Paciente> actualizar(@PathVariable Long id, @RequestBody Paciente p) {
        var act = pacienteService.updatePaciente(id, p);
        return assembler.toModel(act);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar paciente")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        pacienteService.deletePaciente(id);
        return ResponseEntity.noContent().build();
    }
}
