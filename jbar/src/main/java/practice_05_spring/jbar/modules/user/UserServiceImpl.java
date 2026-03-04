package practice_05_spring.jbar.modules.user;

import org.springframework.stereotype.Service;
import practice_05_spring.jbar.modules.user.dto.CreateUserDto;
import practice_05_spring.jbar.modules.user.dto.UserDto;
import practice_05_spring.jbar.modules.user.model.User;
import practice_05_spring.jbar.utils.CurpValidator;
import practice_05_spring.jbar.utils.ValidationException;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class UserServiceImpl implements UserService {

    private final List<User> users = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);
    private final AtomicInteger consecutive = new AtomicInteger(1);

    @Override
    public List<UserDto> findAll() {
        return users.stream().map(UserDto::new).toList();
    }

    @Override
    public UserDto save(CreateUserDto dto) {
        validate(dto);
        User user = new User(
                idCounter.getAndIncrement(),
                dto.getName(),
                dto.getAge(),
                dto.getCurp(),
                dto.getBirthDate(),
                null
        );
        users.add(user);
        return new UserDto(user);
    }

    @Override
    public UserDto generateIdentifier(Long id) {
        User user = users.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ValidationException("User not found with id: " + id));

        user.setIdentifier(buildIdentifier(user.getCurp()));
        return new UserDto(user);
    }

    private void validate(CreateUserDto dto) {
        String curp = dto.getCurp();

        if (!CurpValidator.isValidLength(curp)) {
            throw new ValidationException("CURP must be exactly 18 characters");
        }

        if (dto.getBirthDate() == null) {
            throw new ValidationException("birthDate is required");
        }

        if (!CurpValidator.birthDateMatchesCurp(curp, dto.getBirthDate())) {
            throw new ValidationException("Birth date (day, month, year) does not match the CURP");
        }

        if (!CurpValidator.ageMatchesBirthDate(dto.getAge(), dto.getBirthDate())) {
            throw new ValidationException("Age does not match the provided birth date");
        }
    }

    private String buildIdentifier(String curp) {
        String prefix = curp.substring(0, 4).toUpperCase();
        String suffix = curp.substring(curp.length() - 2).toUpperCase();
        return prefix + suffix + String.format("%03d", consecutive.getAndIncrement());
    }
}
