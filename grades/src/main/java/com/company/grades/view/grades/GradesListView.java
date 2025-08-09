package com.company.grades.view.grades;

import com.company.grades.entity.Grades;
import com.company.grades.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;


@Route(value = "gradeses", layout = MainView.class)
@ViewController(id = "Grades.list")
@ViewDescriptor(path = "grades-list-view.xml")
@LookupComponent("gradesesDataGrid")
@DialogMode(width = "64em")
public class GradesListView extends StandardListView<Grades> {
}