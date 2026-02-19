package com.example.simple_crud.dto;

public class PrisonerDTO {
    private Long id;
    private String name;
    private Integer age;
    private String description;

    public PrisonerDTO() {}

    public PrisonerDTO(Long id, String description, Integer age, String name) {
        this.id = id;
        this.description = description;
        this.age = age;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
