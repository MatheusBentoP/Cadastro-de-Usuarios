package br.com.CadastroDeUsuarios.dto.request;

import jakarta.validation.constraints.*;



public record LoginRequest(@NotEmpty(message = "Email é obrigatorio") String email,
                           @NotEmpty(message = "Senha é obrigatoria") String password){}
