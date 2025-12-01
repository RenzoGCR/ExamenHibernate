package org.example;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Representa la opinión de un usuario sobre una película.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "opinion")
public class Opinion {
    /**
     * Identificador único de la opinión que se genera automáticamente.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    /**
     * El texto o contenido de la opinión.
     */
    @Lob
    @Column(name = "descripcion")
    private String descripcion;

    /**
     * El nombre del usuario que ha escrito la opinión.
     * No puede ser nulo.
     */
    @Column(name = "usuario", nullable = false, length = 64)
    private String usuario;

    /**
     * La puntuación numérica dada a la película en esta opinión.
     */
    @Column(name = "puntuacion")
    private Integer puntuacion;

    /**
     * La película a la que está asociada esta opinión.
     * Establece una relación muchos-a-uno, donde muchas opiniones pueden pertenecer a una película.
     * La columna 'pelicula_id' en la tabla 'opinion' actuará como clave foránea.
     */
    @ManyToOne
    @JoinColumn (name = "pelicula_id")
    private Pelicula pelicula;



}