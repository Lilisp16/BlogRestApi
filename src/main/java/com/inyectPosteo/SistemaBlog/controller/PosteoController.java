package com.inyectPosteo.SistemaBlog.controller;


import com.inyectPosteo.SistemaBlog.model.Posteo;
import com.inyectPosteo.SistemaBlog.service.PosteoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PosteoController {

    private final PosteoService posteoService;

    public PosteoController(PosteoService posteoService){
        this.posteoService = posteoService;
    }


    @GetMapping("/posteos")
    public List<Posteo> getAllPosteos(){
        return posteoService.findAll();
    }

    @GetMapping("/posteos/{id}")
    public Posteo getPosteoByid(@PathVariable Long id){
        return posteoService.findById(id);
    }

    @PostMapping("/posteos")
    public void crearPosteo(@RequestBody Posteo posteo){
        posteoService.save(posteo);
    }

    @PutMapping("/posteos/{id}")
    public void actualizarPosteo(@PathVariable Long id, @RequestBody Posteo posteo){
        posteoService.update(id, posteo);
    }

    @DeleteMapping("/posteos/{id}")
    public void eliminarPosteo(@PathVariable Long id){
        posteoService.deleteById(id);
    }



}
