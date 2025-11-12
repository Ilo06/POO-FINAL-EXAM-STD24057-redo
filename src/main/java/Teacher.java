import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class Teacher extends User {
    private String speciality;

    public Teacher(int id, String name, String firstName, Date birthDate, String email, String phoneNumber, String speciality) {
        super(id, name, firstName, birthDate, email, phoneNumber);
        this.speciality = speciality;
    }
}
