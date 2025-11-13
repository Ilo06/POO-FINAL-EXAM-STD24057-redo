import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GradeService {
    private final Map<Exam, Map<Student, Grade>> examGrades;

    public GradeService(Map<Exam, Map<Student, Grade>> examGrades) {
        this.examGrades = examGrades;
    }

    public double getExamGrade(Exam exam, Student student, Instant t) {
        Grade g = examGrades.getOrDefault(exam, Map.of()).get(student);

        if (g == null) throw new IllegalArgumentException("No grade found for student " + student);

        return g.getValueAt(t);
    }

    public double getCourseGrade(Course course, Student student, Instant t) {
        List<Exam> courseExams = examGrades.keySet().stream()
                .filter(exam -> exam.getCourse().equals(course))
                .toList();
        double num = 0.0;
        int coeff = 0;
        for (Exam exam : courseExams) {
            Map<Student, Grade> studentsGrades = examGrades.getOrDefault(exam, Map.of());
            Grade g = studentsGrades.get(student);
            if (g != null) {
                double value = g.getValueAt(t);
                num += value * exam.getCoefficient();
                coeff += exam.getCoefficient();
            }
        }
        if (coeff == 0.0) throw new IllegalArgumentException("Aucune note prise en compte pour cet étudiant");
        return num / coeff;
    }
}
