package com.company.students.view.contact;

import com.company.students.entity.Contact;
import com.company.students.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;


@Route(value = "contacts", layout = MainView.class)
@ViewController(id = "Contact.list")
@ViewDescriptor(path = "contact-list-view.xml")
@LookupComponent("contactsDataGrid")
@DialogMode(width = "64em")
public class ContactListView extends StandardListView<Contact> {
}