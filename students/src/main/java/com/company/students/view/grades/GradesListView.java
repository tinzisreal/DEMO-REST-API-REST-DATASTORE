package com.company.students.view.grades;

import com.company.students.entity.Grades;
import com.company.students.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;

@Route(value = "gradeses", layout = MainView.class)
@ViewController(id = "Grades.list")
@ViewDescriptor(path = "grades-list-view.xml")
@LookupComponent("gradesesDataGrid")
@DialogMode(width = "50em")
public class GradesListView extends StandardListView<Grades> {

}
