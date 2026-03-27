package com.senai.ads.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.senai.ads.Model.Professor;

@Repository
public interface ProfessorDao extends JpaRepository<Professor, Integer> {

}
