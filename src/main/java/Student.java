import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class Student extends User {
    private String group;
    private Tutor tutor;

    public Student(int id, String name, String firstName, Date birthDate, String email, String phoneNumber, String group, Tutor tutor) {
        super(id, name, firstName, birthDate, email, phoneNumber);
        this.group = group;
        this.tutor = tutor;
    }
}
