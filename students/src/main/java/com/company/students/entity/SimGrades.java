//package com.company.students.entity;
//
//import io.jmix.core.entity.annotation.JmixGeneratedValue;
//import io.jmix.core.metamodel.annotation.JmixEntity;
//import io.jmix.core.metamodel.annotation.JmixProperty;
//import jakarta.persistence.*;
//
//import java.util.UUID;
//@JmixEntity
//@Table(name = "SIM_GRADES")
//@Entity
//public class SimGrades {
//    @JmixGeneratedValue
//    @Id
//    @Column(name = "ID", nullable = false)
//    private UUID id;
//
//    @Column(name = "GRADE_ID")
//    private UUID gradeId;
//
//    @JmixProperty
//    @Transient
//    private Grades grade;
//
//    public Grades getGrade() { return grade; }
//    public void setGrade(Grades grade) {
//        this.grade = grade;
//        this.gradeId = grade != null ? grade.getId() : null; // đồng bộ FK
//    }
//
//    public UUID getGradeId() { return gradeId; }
//    public void setGradeId(UUID gradeId) { this.gradeId = gradeId; }
//
//    public UUID getId() { return id; }
//    public void setId(UUID id) { this.id = id; }
//}