package com.example.demo.service;

import com.example.demo.model.Producto;

import java.util.List;
import java.util.Optional;

//se ponen los metodos que usaremos
//le decimos a la clase que ocupe estos métodos
public interface ProductoService {
    Producto saveProducto(Producto producto); //crea el producto como objeto
    Optional<Producto> findById(Long id);
    List<Producto> getAllProducto();
    void deleteProductoById(Long id);



    //esto es todo lo que acá
}
