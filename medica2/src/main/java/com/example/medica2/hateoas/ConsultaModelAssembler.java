package com.example.medica2.hateoas;

import com.example.medica2.controller.ConsultaController;
import com.example.medica2.model.Consulta;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class ConsultaModelAssembler implements RepresentationModelAssembler<Consulta, EntityModel<Consulta>> {

  @Override
  public EntityModel<Consulta> toModel(Consulta c) {
    return EntityModel.of(
      c,
      linkTo(ConsultaController.class).slash(c.getId_consulta()).withSelfRel(),
      linkTo(ConsultaController.class).withRel("consulta")
    );
  }
}