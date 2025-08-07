package com.itb.inf2cm.pizzariac.controller;


import com.itb.inf2cm.pizzariac.model.entity.Categoria;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping
public class CategoriaController {

    List<Categoria> categorias = new ArrayList<Categoria>();


    public List<Categoria> findAll() {

        Categoria p1 = new Categoria();
        p1.setNome("Pizza");
        Categoria p2 = new Categoria();
        p2.setNome("Refrigerante");

        categorias.add(p1);
        categorias.add(p2);

        return categorias;
    }
}
