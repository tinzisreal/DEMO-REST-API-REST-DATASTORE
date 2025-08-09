package com.company.students.entity;

import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.UUID;

@JmixEntity
@Table(name = "STUDENTS")
@Entity
public class Students {
    @JmixGeneratedValue
    @Id
    @Column(name = "ID", nullable = false)
    private UUID id;

    @Version
    @Column(name = "VERSION", nullable = false)
    private Integer version;

    @InstanceName
    @NotNull
    @Column(name = "NAME", nullable = false)
    private String name;

    @NotNull
    @Column(name = "GENDER", nullable = false)
    private String gender;

    // FK thực sự lưu trong DB local
    @Column(name = "GRADE_ID")
    private UUID gradeId;

    @Email
    @Column(name = "EMAIL")
    private String email;

    @Composition
    @OneToMany(mappedBy = "student")
    private List<Contact> contacts;

    @JmixProperty
    @Transient
    @DependsOnProperties("gradeId")
    private Grades grade;

    public Grades getGrade() {
        return grade;
    }

    // Students.java
    public void setGrade(Grades grade) {
        this.grade = grade;
        this.gradeId = (grade != null ? grade.getId() : null); // QUAN TRỌNG
    }


    // --- getters/setters ---
    public UUID getGradeId() { return gradeId; }
    public void setGradeId(UUID gradeId) { this.gradeId = gradeId; }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public List<Contact> getContacts() {
        return contacts;
    }

    public void setContacts(List<Contact> contacts) {
        this.contacts = contacts;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Gender getGender() {
        return gender == null ? null : Gender.fromId(gender);
    }

    public void setGender(Gender gender) {
        this.gender = gender == null ? null : gender.getId();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getVersion() {
        return version;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

}