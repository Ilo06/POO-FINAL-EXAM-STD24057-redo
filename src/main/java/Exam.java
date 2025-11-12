import lombok.*;

import java.time.Instant;

@Getter
@Setter
@ToString
@AllArgsConstructor
@EqualsAndHashCode
public class Exam {
    private int id;
    private String title;
    private Course course;
    private Instant dateTime;
    private int coeff;
}
