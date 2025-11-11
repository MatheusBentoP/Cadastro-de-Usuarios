package br.com.CadastroDeUsuarios.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class Usercontroller {

    @GetMapping("/dashboard")
    public String userDashboard(){
        return "Usu[ario autenticado (USER OU ADMIN) acessa!";
    }
}
