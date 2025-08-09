package com.company.students.view.grades;

import com.company.students.entity.Grades;
import com.company.students.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.EditedEntityContainer;
import io.jmix.flowui.view.StandardDetailView;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;

@Route(value = "gradeses/:id", layout = MainView.class)
@ViewController(id = "Grades.detail")
@ViewDescriptor(path = "grades-detail-view.xml")
@EditedEntityContainer("gradesDc")
public class GradesDetailView extends StandardDetailView<Grades> {

}
