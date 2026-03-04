package practice_05_spring.jbar.modules.user.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import practice_05_spring.jbar.modules.user.model.User;
import java.time.LocalDate;

public class UserDto {

    private Long id;
    private String name;
    private int age;
    private String curp;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthDate;

    private String identifier;

    public UserDto() {}

    public UserDto(User user) {
        this.id = user.getId();
        this.name = user.getName();
        this.age = user.getAge();
        this.curp = user.getCurp();
        this.birthDate = user.getBirthDate();
        this.identifier = user.getIdentifier();
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getCurp() { return curp; }
    public LocalDate getBirthDate() { return birthDate; }
    public String getIdentifier() { return identifier; }
}
