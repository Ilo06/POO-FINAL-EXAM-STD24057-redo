import lombok.*;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GradeService {
    private final Map<Exam, Map<Student, Grade>> examGrades;

    public  GradeService(Map<Exam, Map<Student, Grade>> examGrades) {
        this.examGrades = examGrades;
    }

    public double getExamGrade(Exam exam, Student student, Instant t) {
        Grade g = examGrades.getOrDefault(exam, Map.of()).get(student);

        if (g == null) throw new IllegalArgumentException("No grade found for student " + student);

        return g.getValueAt(t);
    }

    public double getCourseGrade(Course course, Student student, Instant t) {
        List<Exam> courseExam = examGrades.keySet()
                .stream()
                .filter(exam -> exam.getCourse().equals(course)).toList();

        double total = 0;
        int coeff = 0;

        for (Exam exam : courseExam) {
            Map<Student, Grade> studentsGrades = examGrades.getOrDefault(exam, Map.of());
            Grade g = studentsGrades.get(student);

            if (g != null) {
                double value = g.getValueAt(t);
                total += value * exam.getCoeff();
                coeff += exam.getCoeff();
            }
        }

        if (coeff == 0) return 0;
        return total / coeff;

    }
}
