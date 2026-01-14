package com.inyectPosteo.SistemaBlog.service;


import com.inyectPosteo.SistemaBlog.model.Comment;
import com.inyectPosteo.SistemaBlog.repository.IcommentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CommentService {

    private final IcommentRepository commentRepository;

    public CommentService(IcommentRepository commentRepository){
        this.commentRepository = commentRepository;
    }


    //Obtenemos todos los comentarios
    public List<Comment> findAll(){
        return commentRepository.findAll();
    }


    //obtenemos comentarios por id
    public Comment findById (Long id){
        Optional<Comment> optionalComment = commentRepository.findById(id);
        return optionalComment.orElseThrow(() -> new RuntimeException("Comentario no encontrado: " + id));
    }

    //guardamos un comentario nuevo
    public Comment save(Comment comentario){
       return commentRepository.save(comentario);
    }

    //actualizamos un comentario existente
    public Comment update(Long id, Comment comentarioActualizado){
        Comment comentario = findById(id);
        comentario.setText(comentarioActualizado.getText());
        comentario.setPost(comentarioActualizado.getPost());                         // aqui asigna el post asociado
        return commentRepository.save(comentario);
    }

    //eliminar un comentario por id
    public void deleteById(Long id){
        Comment comentario = findById(id);
        commentRepository.deleteById(id);
    }


}
