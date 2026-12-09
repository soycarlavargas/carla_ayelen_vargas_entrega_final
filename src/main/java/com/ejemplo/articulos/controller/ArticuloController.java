package com.ejemplo.articulos.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

import com.ejemplo.articulos.model.Articulo;
import com.ejemplo.articulos.service.ArticuloService;

@RestController
@RequestMapping("/api/articulos")
@CrossOrigin(origins = "*")
public class ArticuloController {
    private final ArticuloService articuloService;

    @Autowired
    public ArticuloController(ArticuloService articuloService) {
        this.articuloService = articuloService;
    }

    @GetMapping
    public List<Articulo> listar() {
        return articuloService.listarArticulos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Articulo> obtenerPorId(@PathVariable Long id) {
        Optional<Articulo> articulo = articuloService.obtenerArticuloPorId(id);

        if (articulo.isPresent()) {
            return ResponseEntity.ok(articulo.get());
        }

        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Articulo> crear(@Valid @RequestBody Articulo articulo) {
        Articulo creado = articuloService.guardarArticulo(articulo);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Articulo> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Articulo articulo) {

        Optional<Articulo> existente = articuloService.obtenerArticuloPorId(id);

        if (existente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Articulo actualizado = articuloService.actualizarArticulo(id, articulo);
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        Optional<Articulo> existente = articuloService.obtenerArticuloPorId(id);

        if (existente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        articuloService.eliminarArticulo(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Articulo>> buscarPorNombre(
            @RequestParam String nombre) {

        List<Articulo> articulos = articuloService.buscarPorNombre(nombre);

        if (articulos.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(articulos);
    }

    @GetMapping("/buscar/exacto")
    public ResponseEntity<List<Articulo>> buscarPorNombreExacto(
            @RequestParam String nombre) {

        List<Articulo> articulos = articuloService.buscarPorNombreExacto(nombre);

        if (articulos.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(articulos);
    }

    @GetMapping("/precio/rango")
    public ResponseEntity<List<Articulo>> buscarPorRangoDePrecios(
            @RequestParam Double minimo,
            @RequestParam Double maximo) {

        if (minimo > maximo) {
            return ResponseEntity.badRequest().build();
        }

        List<Articulo> articulos =
                articuloService.buscarPorRangoDePrecios(minimo, maximo);

        if (articulos.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(articulos);
    }

    @GetMapping("/ordenar/precio")
    public ResponseEntity<List<Articulo>> ordenarPorPrecio(
            @RequestParam(defaultValue = "asc") String orden) {

        if (!"asc".equalsIgnoreCase(orden) && !"desc".equalsIgnoreCase(orden)) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(articuloService.ordenarPorPrecio(orden));
    }
}
