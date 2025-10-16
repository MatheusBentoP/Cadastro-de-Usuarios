package br.com.CadastroDeUsuarios.dto.response;


public record UserResponse(Long id, String name, String email, Integer age) {
}