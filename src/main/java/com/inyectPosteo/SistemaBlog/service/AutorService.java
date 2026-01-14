package com.inyectPosteo.SistemaBlog.service;

import com.inyectPosteo.SistemaBlog.model.Autor;
import com.inyectPosteo.SistemaBlog.model.Posteo;
import com.inyectPosteo.SistemaBlog.repository.IautorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AutorService {



    private final IautorRepository autorRepository;


    // Inyección por constructor aquí Spring inyecta automáticamente el repositorio
    public AutorService(IautorRepository autorRepository){
        this.autorRepository = autorRepository;
    }


    //listamos todos los autores
    public List<Autor> findAll(){
        return autorRepository.findAll();
    }


    //buscar el autor por el id
    public Autor findById(Long id){
        Optional<Autor> autorOpcional = autorRepository.findById(id);
        return autorOpcional.orElseThrow(() -> new RuntimeException("Autor no encontrado: " + id));
    }

    //guarda el autor nuevo
    public Autor save(Autor autor){
        return autorRepository.save(autor);
    }

    //actualizar datos autor

    public Autor update(Long id, Autor autorActualizado){
        Autor autor = findById(id);
        autor.setNombre(autorActualizado.getNombre());
        autor.setEmail(autorActualizado.getEmail());
        return autorRepository.save(autor);
    }

    //elimina autor
    public void deleteById(Long id){
        Autor autor = findById(id);
        autorRepository.deleteById(id);
    }


    // todos los posteos de un autor
    public List<Posteo> getPosteoByAutorId(Long id){
        Autor autor = findById(id);                                     // aqui reutilizamos el findById que ya lanza la excepcion si no exite
        return autor.getPosts();                                         //getPosts() viene de la relacion OneToMany
    }



}
