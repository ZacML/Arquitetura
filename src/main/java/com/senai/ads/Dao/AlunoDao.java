package com.senai.ads.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.senai.ads.Model.Aluno;

@Repository
public interface AlunoDao extends JpaRepository<Aluno, Integer> {

}
