package com.company.grades.view.simstudent;

import com.company.grades.entity.SimStudent;
import com.company.grades.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.EditedEntityContainer;
import io.jmix.flowui.view.StandardDetailView;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;

@Route(value = "sim-students/:id", layout = MainView.class)
@ViewController(id = "SimStudent.detail")
@ViewDescriptor(path = "sim-student-detail-view.xml")
@EditedEntityContainer("simStudentDc")
public class SimStudentDetailView extends StandardDetailView<SimStudent> {
}