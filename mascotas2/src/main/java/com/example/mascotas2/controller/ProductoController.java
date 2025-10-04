package com.example.mascotas2.controller;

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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.mascotas2.hateoas.ProductoModelAssembler;
import com.example.mascotas2.model.Producto;
import com.example.mascotas2.service.ProductoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

import java.net.URI;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/producto")
@Tag(name = "Productos", description = "CRUD de productos con HATEOAS")
public class ProductoController {
    @Autowired
    private ProductoService productoService;
    private final ProductoModelAssembler assembler;

    public ProductoController(ProductoService productoService, ProductoModelAssembler assembler) {
        this.productoService = productoService;
        this.assembler = assembler;
    }

    @GetMapping
    @Operation(summary = "Listar productos", description = "Devuelve colección HATEOAS")
    public CollectionModel<EntityModel<Producto>> getAllProductos() {
        var models = productoService.getAllProductos().stream()
                .map(assembler::toModel)
                .collect(Collectors.toList());
        return CollectionModel.of(models,
                linkTo(methodOn(ProductoController.class).getAllProductos()).withSelfRel());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener producto por id")
    public EntityModel<Producto> getProductoById(@PathVariable Long id) {
        var producto = productoService.getProductoById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + id));
        return assembler.toModel(producto);
    }

    @PostMapping
    @Operation(summary = "Crear producto")
    public ResponseEntity<EntityModel<Producto>> addProducto(@RequestBody Producto prod) {
        var guardado = productoService.addProducto(prod);
        var model = assembler.toModel(guardado);
        URI location = linkTo(methodOn(ProductoController.class).getProductoById(guardado.getId_producto())).toUri();
        return ResponseEntity.created(location).body(model);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar producto")
    public EntityModel<Producto> updateProducto(@PathVariable Long id, @RequestBody Producto prod) {
        var actualizado = productoService.updateProducto(id, prod);
        return assembler.toModel(actualizado);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar producto")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {
        productoService.deleteProducto(id);
        return ResponseEntity.noContent().build();
    }

}
