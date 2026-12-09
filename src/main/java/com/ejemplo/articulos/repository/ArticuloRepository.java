package com.ejemplo.articulos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ejemplo.articulos.model.Articulo;

@Repository 
public interface ArticuloRepository extends JpaRepository<Articulo, Long> {
    List<Articulo> findByNombreIgnoreCase(String nombre);
    List<Articulo> findByNombreContainingIgnoreCase(String nombre);
    List<Articulo> findByPrecioBetween(Double precioMinimo, Double precioMaximo);
    List<Articulo> findAllByOrderByPrecioAsc();
    List<Articulo> findAllByOrderByPrecioDesc();
}
