package com.inyectPosteo.SistemaBlog.model;


import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.List;

@Entity                                                                         //le dice a JPA que esta clase es una entidad que se guarda en la base de datos.
@Table(name = "posteos")                                                          // nombre de la tabla en MySQL

public class Posteo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Este campo no puede estar vacío")
    @Size(max = 100, message = "El título no puede tener más de 100 caracteres")
    private String titulo;

    @NotBlank(message = "Este campo no puede estar vacío")
    @Lob                                                                            // Esto indica que puede ser un texto largo en la base de datos
    private String contenido;

    @Column(nullable = false, updatable = false)
    private LocalDateTime fechaCreacion = LocalDateTime.now();

    public Posteo() {
        this.fechaCreacion = LocalDateTime.now();                                   // se inicializa automáticamente
    }

    public Posteo(Long id, String titulo, String contenido, LocalDateTime fechaCreacion) {
        this.id = id;
        this.titulo = titulo;
        this.contenido = contenido;
        this.fechaCreacion = fechaCreacion;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }


    @ManyToOne                                              //muchos posteos pueden pertenecer a un solo autor
    @JoinColumn(name = "autor_id", nullable = false)        // con esto creamos la columna autor_id en la tabla posts para la relacion obligatoria con nullable= false
    @JsonBackReference
    private Autor autor;

    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL)
    @JsonIgnoreProperties("post")                                   //con esto ignora la referencia al post en cada comentario
    private List<Comment> comentarios;

    @PrePersist
    public void prePersist(){                                     //Asigna la fecha actual a fechaCreacion si no se ha definido. @Prepersist Se ejecuta justo antes de que JPA inserte el registro en la base de datos para que no me aparzca la fecha null.
        this.fechaCreacion = LocalDateTime.now();
    }



    // y ahora si voy a generar el get y set

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }
}