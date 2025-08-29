package com.example.views;

import com.vaadin.flow.component.html.H1;
import com.vaadin.testbench.unit.SpringUIUnitTest;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class ParallelCTest extends SpringUIUnitTest {

    @Test
    @WithMockUser
    public void test1_C() throws InterruptedException {
        Thread.sleep(100); // Simulate some work
        MainView view = navigate(MainView.class);
        assertNotNull(view);
        H1 title = $(H1.class).first();
        assertEquals("Main View", title.getText());
        System.out.println("ParallelCTest.test1 completed");
    }

    @Test
    @WithMockUser
    public void test2_C() throws InterruptedException {
        Thread.sleep(100);
        MainView view = navigate(MainView.class);
        assertNotNull(view);
        System.out.println("ParallelCTest.test2 completed");
    }

    @Test
    @WithMockUser(roles = "USER")
    public void test3_C() throws InterruptedException {
        Thread.sleep(100);
        SecondView view = navigate(SecondView.class);
        assertNotNull(view);
        H1 title = $(H1.class).first();
        assertEquals("Second View", title.getText());
        System.out.println("ParallelCTest.test3 completed");
    }
}
