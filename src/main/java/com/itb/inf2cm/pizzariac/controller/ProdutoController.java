package com.itb.inf2cm.pizzariac.controller;


import com.itb.inf2cm.pizzariac.model.entity.Produto;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/produto")
public class ProdutoController {

    List<Produto> produtos = new ArrayList<Produto>();


    public List<Produto> findAll() {

        Produto p1 = new Produto();
        p1.setId(1l);
        p1.setNome("Pizza de Calabreza");

        produtos.add(p1);


        Produto p2 = new Produto();
        p2.setId(2l);
        p2.setNome("Pizza de mussarela");

        produtos.add(p2);


        return produtos;
    }



}
