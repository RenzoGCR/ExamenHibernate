package org.example;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa una película en el sistema.
 */
@Data
@Entity
@Table(name = "pelicula")
public class Pelicula {
    /**
     * Identificador único de la película.
     * Es la clave primaria y se genera automáticamente.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    /**
     * Título de la película.
     * No puede ser nulo.
     */
    @Column(name = "titulo", nullable = false)
    private String titulo;

    /**
     * Lista de opiniones asociadas a esta película.
     * Establece una relación uno-a-muchos con la entidad Opinion.
     */
    @OneToMany(mappedBy = "pelicula",cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    List<Opinion> opiniones = new ArrayList<Opinion>();

    /**
     * Se encarga de establecer la relación bidireccional, asignando esta película
     * a la opinión antes de añadirla a la lista.
     * @param o La opinión a añadir.
     */
    public void addOpinion(Opinion o){
        o.setPelicula(this);
        this.opiniones.add(o);
    }

}