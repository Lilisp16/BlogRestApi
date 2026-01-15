package com.inyectPosteo.SistemaBlog.model;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

@Entity
@Table(name = "comentarios")                                                             //nombre de la tabla Mysql
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Este campo no puede estar vacío")
    @Lob                                                                             //Large Object, este campo puede guardar textos largos.
    private String text;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();                            // createdAt almancena fecha y hora y LocalDataTime la inicializa automaticamente

    @ManyToOne
    @JoinColumn(name = "post_id", nullable = false)
    @JsonIgnoreProperties("comentarios")
    private Posteo post;

    public Comment() {
    }

    @PrePersist
    public void prePersist(){
        this.createdAt = LocalDateTime.now();
    }


    public Comment(Long id, String text, LocalDateTime createdAt, Posteo post) {
        this.id = id;
        this.text = text;
        this.createdAt = createdAt;
        this.post = post;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Posteo getPost() {
        return post;
    }

    public void setPost(Posteo post) {
        this.post = post;
    }
}
