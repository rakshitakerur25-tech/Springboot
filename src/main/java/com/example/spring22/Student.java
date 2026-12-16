package com.example.spring22;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Student {
    @Id
    private Integer id;
    private String name;
    private String branch;
    private Integer age;

    public Student(){

    }

    public Student(Integer id, String name, String branch, Integer age) {
        this.id = id;
        this.name = name;
        this.branch = branch;
        this.age = age;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getBranch() {
        return branch;
    }

    public Integer getAge() {
        return age;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}


