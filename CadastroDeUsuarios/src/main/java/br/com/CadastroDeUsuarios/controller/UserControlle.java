package br.com.CadastroDeUsuarios.controller;

import br.com.CadastroDeUsuarios.dto.UserRequest;
import br.com.CadastroDeUsuarios.dto.UserResponse;
import br.com.CadastroDeUsuarios.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserControlle {

    private final UserService service;

    public UserControlle(UserService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<UserResponse> registerUser(@Valid @RequestBody UserRequest userRequest){
        UserResponse newUserResponse = service.saveUser(userRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(newUserResponse);
    }
}
