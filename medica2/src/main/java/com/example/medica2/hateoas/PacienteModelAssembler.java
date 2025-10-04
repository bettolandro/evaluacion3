package com.example.medica2.hateoas;

import com.example.medica2.controller.PacienteController;
import com.example.medica2.model.Paciente;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class PacienteModelAssembler implements RepresentationModelAssembler<Paciente, EntityModel<Paciente>> {

  @Override
  public EntityModel<Paciente> toModel(Paciente p) {
    // Evitamos depender del nombre de métodos: usamos el path base y el id
    return EntityModel.of(
      p,
      linkTo(PacienteController.class).slash(p.getId_paciente()).withSelfRel(),
      linkTo(PacienteController.class).withRel("paciente")
    );
  }
}
