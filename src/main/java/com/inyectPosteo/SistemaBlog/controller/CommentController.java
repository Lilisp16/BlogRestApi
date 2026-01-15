package com.inyectPosteo.SistemaBlog.controller;

import com.inyectPosteo.SistemaBlog.model.Comment;
import com.inyectPosteo.SistemaBlog.service.CommentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comentarios")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService){
        this.commentService = commentService;
    }


    @GetMapping
    public List<Comment> getAllComentarios(){
        return commentService.findAll();
    }

    // GET por id
    @GetMapping("/{id}")
    public Comment getById(@PathVariable Long id){
        return commentService.findById(id);
    }

    //POST comentario
    @PostMapping
    public Comment crear(@RequestBody Comment comentario){
        return commentService.save(comentario);
    }

    // PUT comentario
    @PutMapping("/{id}")
    public Comment actualizarComentario(@PathVariable Long id, @RequestBody Comment comentario){
        return commentService.update(id, comentario);
    }

    //DELETE comentario
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        commentService.deleteById(id);
    }
}
