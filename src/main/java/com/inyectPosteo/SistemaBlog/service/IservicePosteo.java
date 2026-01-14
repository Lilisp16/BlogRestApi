package com.inyectPosteo.SistemaBlog.service;

import com.inyectPosteo.SistemaBlog.model.Posteo;

import java.util.List;

public interface IservicePosteo {

    List<Posteo> findAll();
    Posteo findById(Long id);


    //firma de la interfaz
    Posteo update(Long id, Posteo posteoActualizado);

    void deleteById(Long id);



    void save(Posteo posteo);
}
