package com.inyectPosteo.SistemaBlog.service;


import com.inyectPosteo.SistemaBlog.model.Posteo;
import com.inyectPosteo.SistemaBlog.repository.IposteoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PosteoService implements IservicePosteo {

    private final IposteoRepository posteoRepository;    // parariable que usa service para acceder  a la base de datos

    public PosteoService(IposteoRepository posteoRepository) {
        this.posteoRepository = posteoRepository;
    }



    // GET para todos los post
    @Override
    public List<Posteo> findAll() {
        return posteoRepository.findAll();              //retorna todos los post
    }



    //metodo para taer datos GEt. Buscamos los post por id
    @Override
    public Posteo findById(Long id) {
        Optional<Posteo> posteoOptional = posteoRepository.findById(id);
        return posteoOptional.orElseThrow(() -> new RuntimeException("Post no encontrado: " + id));
    }


    //metodo para usar PUT y acutalizar
    @Override
    public Posteo update(Long id, Posteo posteoActualizado){
        Posteo posteoActual = findById(id);      // busca el post original
        posteoActual.setTitulo(posteoActualizado.getTitulo());   // actualizamos dato post
        posteoActual.setContenido(posteoActualizado.getContenido());   // actualizamos dato post
        posteoActual.setAutor(posteoActualizado.getAutor());   // actualizamos dato post
        return posteoRepository.save(posteoActual);    //guardamos
    }


    // metodo para eliminar DELETE
    @Override
    public void deleteById(Long id){
        Posteo posteo = findById(id);   // esto lanza el RuntimeException si el post no exite con findbyId
    posteoRepository.deleteById(id);    // aqui lo eliminamos
    }




    // metodo para ENVIAR POST
    @Override
    public void save(Posteo posteo) {
        posteoRepository.save(posteo);

    }



}
