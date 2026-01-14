package com.inyectPosteo.SistemaBlog.repository;

import com.inyectPosteo.SistemaBlog.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IcommentRepository extends JpaRepository<Comment, Long> {
}
