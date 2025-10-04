package com.example.medica2.hateoas;

import com.example.medica2.controller.DoctorController;
import com.example.medica2.model.Doctor;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class DoctorModelAssembler implements RepresentationModelAssembler<Doctor, EntityModel<Doctor>> {

  @Override
  public EntityModel<Doctor> toModel(Doctor d) {
    return EntityModel.of(
      d,
      linkTo(DoctorController.class).slash(d.getId_doctor()).withSelfRel(),
      linkTo(DoctorController.class).withRel("doctor")
    );
  }
}
