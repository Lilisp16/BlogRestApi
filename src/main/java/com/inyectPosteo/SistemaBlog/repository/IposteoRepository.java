package com.inyectPosteo.SistemaBlog.repository;

import com.inyectPosteo.SistemaBlog.model.Posteo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IposteoRepository extends JpaRepository<Posteo, Long> {




    //cuando usamos Spring Data JPA y extiendemos JpaRepository, ya tenemos implementados automáticamente estos metodos
    //List<Posteo> getAllPosteos();                                                  // toda la lista de posts
    //Optional<Posteo> getPosteoById(Long id);                                      //devuelve un posteo por el id
    //Posteo savePosteo(Posteo posteo);                                            //creamos o actualizamos el post
    //void deletePosteo(Long id);                                                 //se elimina por id el post



}
