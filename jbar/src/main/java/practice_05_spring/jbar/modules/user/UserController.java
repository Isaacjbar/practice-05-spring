package practice_05_spring.jbar.modules.user;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import practice_05_spring.jbar.model.Response;
import practice_05_spring.jbar.modules.user.dto.CreateUserDto;
import practice_05_spring.jbar.modules.user.dto.UserDto;
import practice_05_spring.jbar.utils.ValidationException;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<Response<List<UserDto>>> findAll() {
        List<UserDto> data = userService.findAll();
        return ResponseEntity.ok(new Response<>(200, "OK", "Users retrieved successfully", data));
    }

    @PostMapping
    public ResponseEntity<Response<UserDto>> create(@RequestBody CreateUserDto dto) {
        try {
            UserDto saved = userService.save(dto);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new Response<>(201, "CREATED", "User created successfully", saved));
        } catch (ValidationException e) {
            return ResponseEntity.badRequest()
                    .body(new Response<>(400, "BAD_REQUEST", e.getMessage(), null));
        }
    }

    @PostMapping("/{id}/identifier")
    public ResponseEntity<Response<UserDto>> generateIdentifier(@PathVariable Long id) {
        try {
            UserDto updated = userService.generateIdentifier(id);
            return ResponseEntity.ok(new Response<>(200, "OK", "Identifier generated successfully", updated));
        } catch (ValidationException e) {
            return ResponseEntity.badRequest()
                    .body(new Response<>(400, "BAD_REQUEST", e.getMessage(), null));
        }
    }
}
