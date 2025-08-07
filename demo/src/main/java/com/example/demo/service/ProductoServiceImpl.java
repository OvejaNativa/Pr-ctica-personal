package com.example.demo.service;

import com.example.demo.model.Producto;
import com.example.demo.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor

public class ProductoServiceImpl implements ProductoService { //
    private final ProductoRepository productoRepository;

  //**  public ProductoServiceImpl (ProductoRepository productoRepository){
    //    this.productoRepository = productoRepository; //esto es la inyección al repositorio automáticamente

    @Override //se implementa metodos
    public Producto saveProducto(Producto producto){
        return productoRepository.save(producto); // crear o actualizar producto *//
    }
    @Override
    public List<Producto> getAllProducto(){
        return productoRepository.findAll(); //devuelve todos los prodcutos
    }
    @Override
    public Optional<Producto> findById(Long Id){
        return productoRepository.findById(Id);
    }
    @Override
    public void deleteProductoById(Long Id){
        productoRepository.deleteById(Id);
    }
}
