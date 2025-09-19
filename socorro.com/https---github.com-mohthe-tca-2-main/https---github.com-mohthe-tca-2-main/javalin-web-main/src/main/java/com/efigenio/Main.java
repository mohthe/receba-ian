package com.efigenio;

import java.util.ArrayList;

import com.efigenio.controllers.CadastroController;
import com.efigenio.controllers.ContatoController;
import com.efigenio.controllers.IndexController;
import com.efigenio.models.*;

import freemarker.template.Configuration;
import io.javalin.Javalin;
import io.javalin.http.staticfiles.Location;
import io.javalin.rendering.template.JavalinFreemarker;

public class Main {
    public static ArrayList<Contato> databaseContato = new ArrayList<>();

    public static void main(String[] args) {

        Configuration cfg = new Configuration(Configuration.VERSION_2_3_34);
        cfg.setClassForTemplateLoading(Main.class, "/templates");
        cfg.setDefaultEncoding("UTF-8");

        Javalin app = Javalin.create(config -> {
            config.staticFiles.add("/public", Location.CLASSPATH);
            config.fileRenderer(new JavalinFreemarker(cfg));
        }).start(7000);

        IndexController indexController = new IndexController();
        ContatoController contatoController = new ContatoController();
        CadastroController cadastroController = new CadastroController();

        app.get("/", indexController.get);
        app.get("/contato", ContatoController.post);
        app.get("/cadastro", cadastroController.get);

    }   
}