package com.yousef.wedding.app.web.dto;

public class AdminCompanionDto {
    public String relation;
    public String name;
    public Integer age;
    public String gender;

    public AdminCompanionDto() {}

    public AdminCompanionDto(String relation, String name, Integer age, String gender) {
        this.relation = relation;
        this.name = name;
        this.age = age;
        this.gender = gender;
    }
}
