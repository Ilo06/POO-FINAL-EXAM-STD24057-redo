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
//    private Exam exam;
    private double initialValue;
    private List<GradeHistory> history = new ArrayList<>();

    public void updateGrade(double newValue, Instant dateTime, String reason){
        this.initialValue = newValue;
        history.add(new GradeHistory(newValue, dateTime, reason));
    }

    public double getValueAt(Instant instant){
        if (history.isEmpty()){
            return initialValue;
        }

        double value = initialValue;

        for (GradeHistory history : history){
            if (history.getDateTime().isAfter(instant)){
                value = history.getNewValue();
            }else {
                break;
            }
        }
         return value;
    }


}
