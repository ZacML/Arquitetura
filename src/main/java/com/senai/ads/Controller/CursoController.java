package com.senai.ads.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.senai.ads.Dao.CursoDao;
import com.senai.ads.Model.Curso;

@Controller
public class CursoController {

    @Autowired
    CursoDao dao;

    @GetMapping("/curso/cadastro")
    public String cadastroCurso() {
        return "cadastroCurso";
    }

    @PostMapping("/curso/novo")
    public String novoCurso(Curso curso) {
        dao.save(curso);
        return "";
    }

}
