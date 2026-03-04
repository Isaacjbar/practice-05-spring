package practice_05_spring.jbar.modules.user.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;

public class User {

    private Long id;
    private String name;
    private int age;
    private String curp;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthDate;

    private String identifier;

    public User() {}

    public User(Long id, String name, int age, String curp, LocalDate birthDate, String identifier) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.curp = curp;
        this.birthDate = birthDate;
        this.identifier = identifier;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getCurp() { return curp; }
    public void setCurp(String curp) { this.curp = curp; }

    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

    public String getIdentifier() { return identifier; }
    public void setIdentifier(String identifier) { this.identifier = identifier; }
}
