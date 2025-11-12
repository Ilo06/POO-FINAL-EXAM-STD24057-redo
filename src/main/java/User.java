import lombok.*;

import java.util.Date;

@Getter
@Setter
@ToString
@EqualsAndHashCode
@AllArgsConstructor
public class User {
    private int id;
    private String name;
    private String firstName;
    private Date birthDate;
    private String email;
    private String phoneNumber;
}
