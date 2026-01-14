package com.inyectPosteo.SistemaBlog.repository;

import com.inyectPosteo.SistemaBlog.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IautorRepository extends JpaRepository<Autor, Long> {
}
