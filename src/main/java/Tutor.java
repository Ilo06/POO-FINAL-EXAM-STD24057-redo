import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class Tutor extends User {
    private String relationship;

    public Tutor(int id, String name, String firstName, Date birthDate, String email, String phoneNumber, String relationship) {
        super(id, name, firstName, birthDate, email, phoneNumber);
        this.relationship = relationship;
    }
}
