package com.example.demo.repository;

import com.example.demo.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository; //se agregan metodos
import org.springframework.stereotype.Repository;

@Repository // esto es un componente de acceso a la base de datos
public interface ProductoRepository extends JpaRepository<Producto, Long> { // métodos: .save() .findById() .findAll() .deleteById() esto hemos ocupado hasta ahora
//no se trabaja más por el momento
}
