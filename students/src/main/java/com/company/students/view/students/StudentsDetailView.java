package com.company.students.view.students;

import com.company.students.entity.Grades;   // DTO RestDataStore (store="grades")
import com.company.students.entity.Students;
import com.company.students.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.core.DataManager;
import io.jmix.flowui.view.*;
import org.springframework.beans.factory.annotation.Autowired;

@Route(value = "studentses/:id", layout = MainView.class)
@ViewController("Students.detail")
@ViewDescriptor("students-detail-view.xml")
@EditedEntityContainer("studentsDc")
public class StudentsDetailView extends StandardDetailView<Students> {

    @Autowired
    private DataManager dataManager;

    // Khi mở màn hình: nếu chỉ có gradeId thì nạp Grades để picker hiện name
    @Subscribe
    public void onBeforeShow(BeforeShowEvent event) {
        Students e = getEditedEntity();
        if (e.getGrade() == null && e.getGradeId() != null) {
            Grades g = dataManager.load(Grades.class)
                    .id(e.getGradeId())
                    .optional()
                    .orElse(null);
            e.setGrade(g); // setter của bạn hãy đồng bộ gradeId
        }
    }

    // Trước khi lưu: đảm bảo gradeId đồng bộ từ picker
    @Subscribe
    public void onBeforeSave(BeforeSaveEvent event) {
        Students e = getEditedEntity();
        // Nếu setter của Students không đồng bộ gradeId, dùng dòng dưới thay cho setGrade(...)
        e.setGradeId(e.getGrade() != null ? e.getGrade().getId() : null);
    }
}
