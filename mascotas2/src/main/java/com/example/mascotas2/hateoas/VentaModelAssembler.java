package com.example.mascotas2.hateoas;

import com.example.mascotas2.controller.VentaController;
import com.example.mascotas2.model.Venta;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class VentaModelAssembler implements RepresentationModelAssembler<Venta, EntityModel<Venta>> {

  @Override
  public EntityModel<Venta> toModel(Venta v) {
    return EntityModel.of(
      v,
      linkTo(methodOn(VentaController.class).getVentaById(v.getId_venta())).withSelfRel(),
      linkTo(methodOn(VentaController.class).getAllVentas()).withRel("ventas")
    );
  }
}
