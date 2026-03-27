package com.senai.ads.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.senai.ads.Model.Curso;

@Repository
public interface CursoDao extends JpaRepository<Curso, Integer> {

}
