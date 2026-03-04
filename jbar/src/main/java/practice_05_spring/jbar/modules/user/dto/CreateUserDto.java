package practice_05_spring.jbar.modules.user.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;

public class CreateUserDto {

    private String name;
    private int age;
    private String curp;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthDate;

    public CreateUserDto() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getCurp() { return curp; }
    public void setCurp(String curp) { this.curp = curp; }

    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
}
