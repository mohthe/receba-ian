package com.efigenio.controllers;

import io.javalin.http.Handler;
import java.util.Map;

public class ContatoController {
    public Handler get = ctx ->{
        ctx.render("contato.ftl");
    };

    public Handler post = ctx ->{
        String nome = ctx.formParam("nome");
        String telefone = ctx.formParam("telefone");
        String email = ctx.formParam("email");
    
        System.out.println(nome);
        System.out.println(telefone);
        System.out.println(email);
        String mensagem = "Contato: " + nome + " cadastrado";

        ctx.render("visualizadorContato.ftl");
        ctx.render("visualizadorContato.ftl", Map.of("mensagem", mensagem));
    
    };
}
