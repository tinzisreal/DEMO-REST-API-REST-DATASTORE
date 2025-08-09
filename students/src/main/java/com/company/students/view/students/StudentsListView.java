package com.company.students.view.students;

import com.company.students.dto.StudentsDto;
import com.company.students.entity.Students;
import com.company.students.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.core.DataManager;
import io.jmix.core.LoadContext;
import io.jmix.flowui.Notifications;
import io.jmix.flowui.ViewNavigators;
import io.jmix.flowui.component.grid.DataGrid;
import io.jmix.flowui.component.propertyfilter.PropertyFilter;
import io.jmix.flowui.kit.action.ActionPerformedEvent;
import io.jmix.flowui.model.CollectionLoader;
import io.jmix.flowui.view.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Route(value = "studentses", layout = MainView.class)
@ViewController("Students.list")
@ViewDescriptor("students-list-view.xml")
@LookupComponent("studentsesDataGrid")
@DialogMode(width = "64em")
public class StudentsListView extends StandardListView<StudentsDto> {

    private final RestClient rest;

    @Autowired
    private ViewNavigators viewNavigators;

    @Autowired
    private Notifications notifications;

    @Autowired
    private DataManager dataManager; // dùng cho phương án editEntity(...)

    public StudentsListView(@Value("${app.apiBaseUrl:http://localhost:8080}") String apiBaseUrl) {
        this.rest = RestClient.builder()
                .baseUrl(apiBaseUrl)
                .defaultHeaders(h -> h.setBasicAuth("admin", "admin"))
                .build();
    }

    @ViewComponent private PropertyFilter<String> nameFilter;
    @ViewComponent private CollectionLoader<StudentsDto> studentsesDl;
    @ViewComponent private DataGrid<StudentsDto> studentsesDataGrid;

    @Install(to = "studentsesDl", target = Target.DATA_LOADER)
    protected List<StudentsDto> loadStudents(LoadContext<StudentsDto> ctx) {
        Integer offset = ctx.getQuery() != null ? ctx.getQuery().getFirstResult() : 0;
        Integer limit  = ctx.getQuery() != null ? ctx.getQuery().getMaxResults()   : 50;

        String raw = (nameFilter != null && nameFilter.getValue() != null)
                ? nameFilter.getValue().trim().toLowerCase()
                : "";

        StudentsDto[] arr = rest.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/students")
                        .queryParam("offset", offset == null ? 0 : offset)
                        .queryParam("limit",  limit == null ? 50 : limit)
                        .queryParam("nameLike", raw)
                        .build())
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .body(StudentsDto[].class);

        return Arrays.asList(arr == null ? new StudentsDto[0] : arr);
    }

    @Subscribe("studentsesDataGrid.createAction")
    public void onCreate(ActionPerformedEvent event) {
        viewNavigators.detailView(this, Students.class)
                .withViewClass(StudentsDetailView.class)
                .newEntity()
                .navigate();
    }

    @Subscribe("studentsesDataGrid.editAction")
    public void onEdit(ActionPerformedEvent event) {
        StudentsDto selected = studentsesDataGrid.getSingleSelectedItem();
        if (selected == null) {
            notifications.show("Chọn 1 dòng để sửa");
            return;
        }

        UUID id = selected.getId();

        // CÁCH 1 (nếu project bạn có method editEntityId – nhiều bản Jmix có):
        // viewNavigators.detailView(this, Students.class)
        //        .withViewClass(StudentsDetailView.class)
        //        .editEntityId(id)
        //        .navigate();

        // CÁCH 2 (tương thích mọi bản): load entity rồi dùng editEntity(...)
        viewNavigators.detailView(this, Students.class)
                .withViewClass(StudentsDetailView.class)
                .editEntity(dataManager.load(Students.class).id(id).one())
                .navigate();
    }

    @Subscribe("studentsesDataGrid.removeAction")
    public void onRemove(ActionPerformedEvent event) {
        StudentsDto selected = studentsesDataGrid.getSingleSelectedItem();
        if (selected == null) {
            notifications.show("Chọn 1 dòng để xóa");
            return;
        }

        rest.delete()
                .uri("/api/students/{id}", selected.getId())
                .retrieve()
                .toBodilessEntity();

        notifications.show("Đã xóa");
        studentsesDl.load();
    }
}
