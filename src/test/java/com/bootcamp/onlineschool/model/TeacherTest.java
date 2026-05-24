package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TeacherTest {

    @Test
    void testTeacherCreation() {

        Teacher teacher = new Teacher(
                "T001",
                "Dr Smith",
                "smith@school.edu",
                45,
                "Mathematics",
                5000
        );

        assertEquals("Dr Smith", teacher.getName());
        assertEquals("Mathematics", teacher.getSubject());
        assertEquals(5000, teacher.getSalary());
    }
}