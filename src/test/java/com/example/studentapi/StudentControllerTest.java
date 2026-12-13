package com.example.studentapi;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class StudentControllerTest {

    @Test
    void createReturnsSavedStudent() {
        StudentRepository repo = Mockito.mock(StudentRepository.class);
        Student s = new Student();
        s.setName("Kamal");
        s.setEmail("kamal@test.com");
        Mockito.when(repo.save(s)).thenReturn(s);

        StudentController controller = new StudentController(repo);

        assertEquals("Kamal", controller.create(s).getName());
    }

    @Test
    void allReturnsStudents() {
        StudentRepository repo = Mockito.mock(StudentRepository.class);
        Student s = new Student();
        s.setName("Nimali");
        Mockito.when(repo.findAll()).thenReturn(List.of(s));

        StudentController controller = new StudentController(repo);

        assertEquals(1, controller.all().size());
    }
}