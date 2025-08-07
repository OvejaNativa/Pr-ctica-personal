package com.example.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//esto es una entidad y esto es todo el codigo que necesitamos
@Entity //esto lo define como entidad, que es una tabla de base de datos
@Table (name = "products")//esto le dice que es una tabla llamada products (que es el nombre de nuestra tabla en la base de datos)
@Data //genera setter, getters, equals y esos métodos
@NoArgsConstructor //notación de lombok para generar un constructor vacío
//es vacío porque JPA exige uno, para que lo construya lombok
@AllArgsConstructor //constructor completo porque sí.
//la forma en que se introducen los datos
//estas son todas las etiquetas que van fuera de la clase.



public class Producto {
    //decirle que esta campo es el id
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //esto será autoincremental en la base de datos, no en el sprint
    @Column(name = "product_id") //no llevan ;
    private Long id;
     @Column(name = )
    private String nombre;
     @Column ()//atributos de la entidad
    private String descripcion;
     @Column ()
    private int precio;
     @ManyToOne
     @JoinColumn(name = "category_id")
    private Categoria categoria;

}
