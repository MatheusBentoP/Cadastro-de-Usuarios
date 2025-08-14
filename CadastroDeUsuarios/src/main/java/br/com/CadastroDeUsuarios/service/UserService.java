package br.com.CadastroDeUsuarios.service;

import br.com.CadastroDeUsuarios.dto.UserRequest;
import br.com.CadastroDeUsuarios.dto.UserResponse;
import br.com.CadastroDeUsuarios.mapper.UserMapper;
import br.com.CadastroDeUsuarios.model.User;
import br.com.CadastroDeUsuarios.repository.IUserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private IUserRepository repository;

    public UserService(IUserRepository repository) {
        this.repository = repository;
    }

    public UserResponse saveUser(UserRequest userDto){
        User user = UserMapper.toEntity(userDto);
        User saved = repository.save(user);
        return UserMapper.toDto(saved);
    }

}
