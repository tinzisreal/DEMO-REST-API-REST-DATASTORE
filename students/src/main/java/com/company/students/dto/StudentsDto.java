package com.company.students.dto;

import com.company.students.entity.Gender;
import io.jmix.core.entity.annotation.JmixId;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import io.jmix.core.metamodel.annotation.JmixProperty;

import java.util.UUID;

@JmixEntity(name = "students_StudentsDto")
public class StudentsDto {

    @JmixId
    private UUID id;

    @InstanceName
    @JmixProperty
    private String name;

    @JmixProperty
    private Gender gender;

    @JmixProperty
    private String email;

    // chọn trên form -> gửi lên API
    @JmixProperty
    private UUID gradeId;

    // chỉ để hiển thị trên lưới
    @JmixProperty
    private String gradeName;

    public StudentsDto() {}

    public StudentsDto(UUID id, String name, Gender gender, String email,
                       UUID gradeId, String gradeName) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.email = email;
        this.gradeId = gradeId;
        this.gradeName = gradeName;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Gender getGender() { return gender; }
    public void setGender(Gender gender) { this.gender = gender; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public UUID getGradeId() { return gradeId; }
    public void setGradeId(UUID gradeId) { this.gradeId = gradeId; }

    public String getGradeName() { return gradeName; }
    public void setGradeName(String gradeName) { this.gradeName = gradeName; }
}
