package br.com.CadastroDeUsuarios.dto.request;

import br.com.CadastroDeUsuarios.model.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

public record RegisterUserRequest(@NotEmpty(message = "Nome é obrigatorio") String name,
                                  @NotEmpty(message = "Email é obrigatorio") String email,
                                  @NotEmpty(message = "Senha é obrigatoria") String password,
                                  Role role) {
}
