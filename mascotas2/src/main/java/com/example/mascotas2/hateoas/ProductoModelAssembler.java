package com.example.mascotas2.hateoas;

import com.example.mascotas2.controller.ProductoController;
import com.example.mascotas2.model.Producto;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class ProductoModelAssembler implements RepresentationModelAssembler<Producto, EntityModel<Producto>> {

  @Override
  public EntityModel<Producto> toModel(Producto p) {
    return EntityModel.of(
      p,
      linkTo(methodOn(ProductoController.class).getProductoById(p.getId_producto())).withSelfRel(),
      linkTo(methodOn(ProductoController.class).getAllProductos()).withRel("productos")
    );
  }
}
