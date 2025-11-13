import lombok.*;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@EqualsAndHashCode
@ToString
public class Exam {
    private int id;
    private Course course;
    private Instant date;
    private int coefficient;

}
