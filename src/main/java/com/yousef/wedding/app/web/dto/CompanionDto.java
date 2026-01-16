package com.yousef.wedding.app.web.dto;

public class CompanionDto {

    private String relation; // e.g. WIFE, SON, DAUGHTER...
    private String name;
    private Integer age;
    private String gender;   // e.g. MALE, FEMALE

    public CompanionDto() {
    }

    public String getRelation() {
        return relation;
    }

    public void setRelation(String relation) {
        this.relation = relation;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
}
