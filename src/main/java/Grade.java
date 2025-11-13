import lombok.*;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@ToString
@AllArgsConstructor
@EqualsAndHashCode
public class Grade {
    private Student student;
    private Exam exam;
    private double initialValue;
    private List<GradeHistory> history = new ArrayList<>();

    public Grade(Student student, Exam exam, double value) {
        this.student = student;
        this.initialValue = value;
        this.exam = exam;
    }

    public void updateGrade(double newValue, Instant dateTime, String reason){
        this.initialValue = newValue;
        history.add(new GradeHistory(newValue, dateTime, reason));
    }

    public double getValueAt(Instant instant) {
        if (history.isEmpty()) {
            return initialValue;
        }
        double value = initialValue;
        for (GradeHistory h : history) {
            if (!h.getDateTime().isAfter(instant)) {
                value = h.getNewValue();
            } else {
                break;
            }
        }
        return value;
    }


}
