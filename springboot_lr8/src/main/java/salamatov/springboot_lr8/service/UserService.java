package salamatov.springboot_lr8.service;

import salamatov.springboot_lr8.dto.UserDto;
import salamatov.springboot_lr8.entity.User;

import java.util.List;

public interface UserService {
    void saveUser(UserDto userDto);
    User findUserByEmail(String email);
    List<UserDto> findAllUsers();
}