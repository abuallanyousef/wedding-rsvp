package com.yousef.wedding.app.domain;

import java.time.Instant;

import jakarta.persistence.*;

@Entity
@Table(name = "guest_companions")
public class GuestCompanion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 64)
    private String token; // FK to Guest.token

    @Column(nullable = false, length = 20)
    private String relation; // WIFE, SON, DAUGHTER, FRIEND, OTHER

    @Column(nullable = false, length = 100)
    private String name;

    private Integer age;

    @Column(length = 10)
    private String gender; // MALE / FEMALE

    private Instant createdAt = Instant.now();

    public Long getId() { return id; }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public String getRelation() { return relation; }
    public void setRelation(String relation) { this.relation = relation; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public Instant getCreatedAt() { return createdAt; }
}
