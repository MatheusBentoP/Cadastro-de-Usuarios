package br.com.CadastroDeUsuarios.controller;

import lombok.Getter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestController {

    @GetMapping
    public String teste(){
        return "É O ESQUADRÃO NÃO TEM JEITO";
    }
}
