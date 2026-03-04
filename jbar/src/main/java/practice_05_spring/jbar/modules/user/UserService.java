package practice_05_spring.jbar.modules.user;

import practice_05_spring.jbar.modules.user.dto.CreateUserDto;
import practice_05_spring.jbar.modules.user.dto.UserDto;

import java.util.List;

public interface UserService {
    List<UserDto> findAll();
    UserDto save(CreateUserDto dto);
    UserDto generateIdentifier(Long id);
}
