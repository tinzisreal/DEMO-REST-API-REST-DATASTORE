package com.company.students.controller;

import com.company.students.dto.StudentsDto;
import com.company.students.entity.Grades;
import com.company.students.entity.Students;
import io.jmix.core.DataManager;
import io.jmix.core.FetchPlan;
import io.jmix.core.FetchPlans;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path = "/api/students", produces = MediaType.APPLICATION_JSON_VALUE)
public class StudentsRestController {

    private final DataManager dataManager;
    private final FetchPlans fetchPlans;

    public StudentsRestController(DataManager dataManager, FetchPlans fetchPlans) {
        this.dataManager = dataManager;
        this.fetchPlans = fetchPlans;
    }

    private StudentsDto toDto(Students s) {
        return new StudentsDto(
                s.getId(),
                s.getName(),
                s.getGender(),
                s.getEmail(),
                s.getGrade() != null ? s.getGrade().getId() : null,
                s.getGrade() != null ? s.getGrade().getName() : null
        );
    }

    private Students fromDto(StudentsDto dto) {
        Students s = dto.getId() != null
                ? dataManager.load(Students.class).id(dto.getId()).one()
                : dataManager.create(Students.class);

        s.setName(dto.getName());
        s.setGender(dto.getGender());
        s.setEmail(dto.getEmail());

        if (dto.getGradeId() != null) {
            Grades g = dataManager.load(Grades.class).id(dto.getGradeId()).one();
            s.setGrade(g);
        } else {
            s.setGrade(null);
        }
        return s;
    }

    @GetMapping
    @PreAuthorize("isAuthenticated()")
    public List<StudentsDto> list(@RequestParam(defaultValue = "0") int offset,
                                  @RequestParam(defaultValue = "50") int limit,
                                  @RequestParam(defaultValue = "") String nameLike) {
        String n = nameLike.isBlank() ? "" : "%" + nameLike.toLowerCase().trim() + "%";

        String jpql = "select s from Students s " +
                "where (:n = '' or lower(s.name) like :n)";

        FetchPlan fp = fetchPlans.builder(Students.class)
                .addFetchPlan(FetchPlan.BASE)
                .add("grade", FetchPlan.BASE)
                .build();

        return dataManager.load(Students.class)
                .query(jpql)
                .parameter("n", n)
                .firstResult(Math.max(0, offset))
                .maxResults(Math.max(1, limit))
                .fetchPlan(fp)
                .list()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public StudentsDto get(@PathVariable UUID id) {
        FetchPlan fp = fetchPlans.builder(Students.class)
                .addFetchPlan(FetchPlan.BASE)
                .add("grade", FetchPlan.BASE)
                .build();

        Students s = dataManager.load(Students.class)
                .id(id)
                .fetchPlan(fp)
                .one();

        return toDto(s);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("isAuthenticated()")
    public StudentsDto create(@RequestBody StudentsDto dto) {
        Students saved = dataManager.save(fromDto(dto));
        return toDto(saved);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("isAuthenticated()")
    public StudentsDto update(@PathVariable UUID id, @RequestBody StudentsDto dto) {
        dto.setId(id);
        Students saved = dataManager.save(fromDto(dto));
        return toDto(saved);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public void delete(@PathVariable UUID id) {
        Students entity = dataManager.load(Students.class).id(id).one();
        dataManager.remove(entity);
    }
}
