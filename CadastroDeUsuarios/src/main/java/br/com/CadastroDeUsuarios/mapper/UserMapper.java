package br.com.CadastroDeUsuarios.mapper;

import br.com.CadastroDeUsuarios.dto.UserRequest;
import br.com.CadastroDeUsuarios.dto.UserResponse;
import br.com.CadastroDeUsuarios.model.User;

public class UserMapper {
    public static User toEntity(UserRequest userRequest){
        User user = new User();
        user.setName(userRequest.getName());
        user.setEmail(userRequest.getEmail());
        user.setAge(userRequest.getAge());
        user.setPassword(userRequest.getPassword());

        return user;
    }

    public static UserResponse toDto(User user){
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getAge()

        );
    }
}
