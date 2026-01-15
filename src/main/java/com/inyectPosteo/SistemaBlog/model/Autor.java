package com.inyectPosteo.SistemaBlog.model;


import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name= "autores")
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Este campo no puede estar vacío")
    private String nombre;

    @NotBlank(message = "Este campo no puede estar vacío")
    @Email(message = "El email debe ser valido")
    private String email;

    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Posteo> posts = new ArrayList<>();


    // cascade = CascadeType.ALL → Propaga todas las operaciones (guardar, actualizar, eliminar) de Autor a sus posts
    // orphanRemoval = true → Si un Post se quita de la lista de posts del Autor, también se elimina de la base de datos


    public Autor() {
    }


    public Autor(Long id, String nombre, String email, List<Posteo> posts) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.posts = posts;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Posteo> getPosts() {
        return posts;
    }

    public void setPosts(List<Posteo> posts) {
        this.posts = posts;
    }
}
