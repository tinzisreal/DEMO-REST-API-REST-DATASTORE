// students/src/main/java/com/company/students/entity/Grades.java
package com.company.students.entity;

import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import io.jmix.core.metamodel.annotation.JmixProperty;
import io.jmix.core.metamodel.annotation.Store;
import io.jmix.restds.annotation.RestDataStoreEntity;
import io.jmix.core.entity.annotation.JmixId;

import java.util.UUID;
@RestDataStoreEntity(remoteName = "Grades")
@Store(name = "grades")
@JmixEntity
public class Grades {
    @JmixGeneratedValue
    @JmixId
    private UUID id;     // id do service 8081 sinh

    @InstanceName
    private String name; // bắt buộc nhập, server @NotNull

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
