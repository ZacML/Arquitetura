package com.senai.ads.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.senai.ads.Dao.ProfessorDao;
import com.senai.ads.Model.Professor;

@Controller
public class ProfessorController {

    @Autowired
    ProfessorDao dao;

    @GetMapping("/professor/cadastro")
    public String cadastroProfessor() {
        return "cadastroProfessor";
    }

    @PostMapping("/professor/novo")
    public String novoProfessor(Professor professor) {
        dao.save(professor);
        return "";
    }

}
