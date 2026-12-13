package com.example.studentapi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.web.server.ResponseStatusException;

class StudentControllerTest {

    private StudentRequest request(String name, String email) {
        StudentRequest r = new StudentRequest();
        r.setName(name);
        r.setEmail(email);
        return r;
    }

    @Test
    void createSavesAndReturnsStudent() {
        StudentRepository repo = Mockito.mock(StudentRepository.class);
        Mockito.when(repo.save(Mockito.any(Student.class)))
                .thenAnswer(i -> i.getArgument(0));
        StudentController controller = new StudentController(repo);

        Student result = controller.create(request("Kamal", "kamal@test.com"));

        assertEquals("Kamal", result.getName());
        assertEquals("kamal@test.com", result.getEmail());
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

    @Test
    void oneReturnsStudent() {
        StudentRepository repo = Mockito.mock(StudentRepository.class);
        Student s = new Student();
        s.setName("Sunil");
        Mockito.when(repo.findById(1L)).thenReturn(Optional.of(s));
        StudentController controller = new StudentController(repo);

        assertEquals("Sunil", controller.one(1L).getName());
    }

    @Test
    void oneThrowsWhenMissing() {
        StudentRepository repo = Mockito.mock(StudentRepository.class);
        Mockito.when(repo.findById(9L)).thenReturn(Optional.empty());
        StudentController controller = new StudentController(repo);

        assertThrows(ResponseStatusException.class, () -> controller.one(9L));
    }

    @Test
    void updateChangesFields() {
        StudentRepository repo = Mockito.mock(StudentRepository.class);
        Student existing = new Student();
        existing.setId(5L);
        existing.setName("Old");
        Mockito.when(repo.findById(5L)).thenReturn(Optional.of(existing));
        Mockito.when(repo.save(Mockito.any(Student.class)))
                .thenAnswer(i -> i.getArgument(0));
        StudentController controller = new StudentController(repo);

        Student result = controller.update(5L, request("New", "new@test.com"));

        assertEquals("New", result.getName());
        assertEquals(5L, result.getId());
    }

    @Test
    void updateThrowsWhenMissing() {
        StudentRepository repo = Mockito.mock(StudentRepository.class);
        Mockito.when(repo.findById(7L)).thenReturn(Optional.empty());
        StudentController controller = new StudentController(repo);

        assertThrows(ResponseStatusException.class,
                () -> controller.update(7L, request("X", "x@test.com")));
    }

    @Test
    void deleteCallsRepository() {
        StudentRepository repo = Mockito.mock(StudentRepository.class);
        StudentController controller = new StudentController(repo);

        controller.delete(3L);

        Mockito.verify(repo).deleteById(3L);
    }

    @Test
    void studentGettersWork() {
        Student s = new Student();
        s.setId(2L);
        s.setName("A");
        s.setEmail("a@b.com");

        assertEquals(2L, s.getId());
        assertEquals("A", s.getName());
        assertEquals("a@b.com", s.getEmail());
    }
}