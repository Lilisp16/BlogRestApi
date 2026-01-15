package com.inyectPosteo.SistemaBlog.controller;


import com.inyectPosteo.SistemaBlog.model.Autor;
import com.inyectPosteo.SistemaBlog.model.Posteo;
import com.inyectPosteo.SistemaBlog.service.AutorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/autores")
public class AutorController {

    private final AutorService autorService;

    //hacemos inyeccion por constructor. Aquí spring conecta Controller - > Service - > Repository - > Base de datos (el service llama al repository el cual conecta con Mysql
    public AutorController(AutorService autorService){
        this.autorService = autorService;

    }

    //POST cear autor
    @PostMapping
    public Autor crearAutor(@RequestBody Autor autor){
        return autorService.save(autor);
    }

   //GET todos los autores
    @GetMapping
    public List<Autor> getAllAutores(){
        return autorService.findAll();

    }

    //GET del posteo por autor
    @GetMapping("/{id}/posteos")
    public List<Posteo> getPosteosPorAutor(@PathVariable Long id){
        return autorService.getPosteoByAutorId(id);                         //llama al servicio par obtener los post por autor

    }


}
