package entities;

import annotation.Column;
import annotation.Table;
import annotation.UserInput;

@Table(name = "trainees")
public class Trainee {

    @Column(name = "id", primaryKey = true)
    @UserInput(prompt = "Enter trainee ID: ")
    private int id;

    @Column(name = "name")
    @UserInput(prompt = "Enter trainee name: ")
    private String name;

    @Column(name = "email")
    @UserInput(prompt = "Enter email: ", regex = "^[A-Za-z0-9+_.-]+@(.+)$")
    private String email;

    @Column(name = "age")
    @UserInput(prompt = "Enter age: ")
    private int age;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
