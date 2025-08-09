package com.company.grades.view.simstudent;

import com.company.grades.entity.SimStudent;
import com.company.grades.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;


@Route(value = "sim-students", layout = MainView.class)
@ViewController(id = "SimStudent.list")
@ViewDescriptor(path = "sim-student-list-view.xml")
@LookupComponent("simStudentsDataGrid")
@DialogMode(width = "64em")
public class SimStudentListView extends StandardListView<SimStudent> {
}