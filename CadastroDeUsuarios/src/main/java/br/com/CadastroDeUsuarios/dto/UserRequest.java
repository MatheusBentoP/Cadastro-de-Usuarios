package br.com.CadastroDeUsuarios.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


public class UserRequest {
    @NotBlank(message = "nome é obrigatorio")
    @Size(min = 2, max = 50, message = "o nome deve ter de 2 a 50 caracteres")
    private String name;

    @Email(message = "email invalido")
    @NotBlank(message = "o email é obrigatorio")
    private String email;

    @Min(value = 10, message = "tem que ter mais que 10 anos para acessar")
    private Integer age;

    @Size(min = 8, max = 20, message = "a senha tem que ter entre 8 a 20 caracteres")
    @Pattern(regexp ="^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,20}$", message = "a senha deve ter ao menos uma letra maiuscula")
    private String password;

    public UserRequest() {
    }

    public UserRequest(String name, String email, Integer age, String password) {
        this.name = name;
        this.email = email;
        this.age = age;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmai (String email) {
        this.email = email;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "UserRequest{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", age=" + age +
                ", password='" + password + '\'' +
                '}';
    }
}

