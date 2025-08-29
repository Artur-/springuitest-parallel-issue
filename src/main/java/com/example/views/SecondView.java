package com.example.views;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import jakarta.annotation.security.RolesAllowed;

@Route("second")
@RolesAllowed("USER")
public class SecondView extends VerticalLayout {
    public SecondView() {
        add(new H1("Second View"));
    }
}
