import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@EqualsAndHashCode
public class Course {
    private int id;
    private Teacher teacher;
    private String label;
    private int credits;
}
