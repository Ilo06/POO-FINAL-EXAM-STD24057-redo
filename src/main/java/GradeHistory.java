import lombok.*;

import java.time.Instant;

@Getter
@Setter
@ToString
@AllArgsConstructor
@EqualsAndHashCode
public class GradeHistory {
    private double newValue;
    private Instant dateTime;
    private String reason;
}
