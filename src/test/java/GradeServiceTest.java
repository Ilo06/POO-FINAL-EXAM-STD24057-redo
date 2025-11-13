import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class GradeServiceTest {
    private Teacher toky;
    private Course prog2;
    private Student rakoto;
    private Exam e1;
    private Exam e2;
    private Grade g1;
    private Grade g2;
    private GradeService service;

    @BeforeEach
    void setUp() {
        toky = new Teacher(1, "Tokimahery", "Ramarozaka", new Date(),
                "Toky@mail.hei.school", "0320000000", "Backend");
        prog2 = new Course(1, toky, "PROG2", 6);
        rakoto = new Student(10, "Rakoto", "Malala", new Date(),
                "rakotomalala@gmail.com", "0321111111", "A1", null);

        e1 = new Exam(5, prog2, Instant.parse("2025-09-01T09:00:00Z"), 3);
        e2 = new Exam(6, prog2, Instant.parse("2025-04-02T09:00:00Z"), 3);

        g1 = new Grade(rakoto, e1, 10.0);
        g2 = new Grade(rakoto, e2, 15.0);
        g2.updateGrade(10.0, Instant.parse("2025-06-01T14:00:00Z"), "rattrapage accepté");

        Map<Student, Grade> grades1 = new HashMap<>();
        grades1.put(rakoto, g1);

        Map<Student, Grade> grades2 = new HashMap<>();
        grades2.put(rakoto, g2);

        Map<Exam, Map<Student, Grade>> allGrades = new HashMap<>();
        allGrades.put(e1, grades1);
        allGrades.put(e2, grades2);

        service = new GradeService(allGrades);
    }

    @Test
    void getExamGrade_returnsInitialGrade_ifBeforeUpdate() {
        double grade = service.getExamGrade(e2, rakoto, Instant.parse("2025-05-01T10:00:00Z"));
        assertEquals(15.0, grade, 0.01);
    }

    @Test
    void getExamGrade_returnsUpdatedGrade_ifAfterUpdate() {
        double grade = service.getExamGrade(e2, rakoto, Instant.parse("2025-07-01T10:00:00Z"));
        assertEquals(10.0, grade, 0.01);
    }

    @Test
    void getCourseGrade_returnsWeightedAverage() {
        double avg = service.getCourseGrade(prog2, rakoto, Instant.parse("2025-07-01T10:00:00Z"));
        assertEquals(10, avg, 0.01);
    }

    @Test
    void getCourseGrade_throwsIfNoGrade() {
        Student other = new Student(11, "Jean", "Paul", new Date(),
                "jeanpaul@gmail.com", "0322222222", "A1", null);
        assertThrows(IllegalArgumentException.class,
                () -> service.getCourseGrade(prog2, other, Instant.now()));
    }
}
