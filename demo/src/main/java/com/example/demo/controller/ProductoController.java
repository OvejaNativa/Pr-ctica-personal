package com.example.demo.controller;
import com.example.demo.model.Producto;
import com.example.demo.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/producto/")
@RequiredArgsConstructor
public class ProductoController {
    private final ProductoService productoService;

    @PostMapping //crea un producto en la base de datos
    public Producto addProducto(@RequestBody Producto producto){ //siempre debe ir un request body en el postmapping
        return productoService.saveProducto(producto);
    }
    @GetMapping("apiListaDeTodo")
    public List<Producto> getAllProducto(){
        return productoService.getAllProducto();
    }

    @GetMapping("EncontrarPorId/{id}")
    public Optional<Producto> findById(@PathVariable Long id){
        return productoService.findById(id);
    }

    @PutMapping("/{id}") // Actualizar producto por ID
    public ResponseEntity<Producto> updateProducto(@PathVariable Long id, @Validated @RequestBody Producto producto) {
        Optional<Producto> existingProducto = productoService.findById(id);
        if (existingProducto.isPresent()) {
            producto.setId(id); // Asegurar que el ID del producto coincida
            Producto updatedProducto = productoService.saveProducto(producto);
            return ResponseEntity.ok(updatedProducto);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}") // Eliminar producto por ID
    public ResponseEntity<Void> deleteProducto(@PathVariable Long id) {
        Optional<Producto> existingProducto = productoService.findById(id);
        if (existingProducto.isPresent()) {
            productoService.deleteProductoById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
