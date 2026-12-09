package com.ejemplo.articulos.service;

import java.util.List;
import java.util.Optional;

import com.ejemplo.articulos.model.Articulo;

public interface ArticuloService {
    List<Articulo> listarArticulos();
    Optional<Articulo> obtenerArticuloPorId(Long id);
    Articulo guardarArticulo(Articulo articulo);
    Articulo actualizarArticulo(Long id, Articulo articulo);
    void eliminarArticulo(Long id);
    List<Articulo> buscarPorNombreExacto(String nombre);
    List<Articulo> buscarPorNombre(String nombre);
    List<Articulo> buscarPorRangoDePrecios(Double precioMinimo, Double precioMaximo);
    List<Articulo> ordenarPorPrecio(String orden);
}
