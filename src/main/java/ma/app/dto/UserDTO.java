package ma.app.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.app.abstraction.AbstractAuditingDTO;

import java.util.Objects;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO extends AbstractAuditingDTO {

    private Long idUser;

    private String username;

    @JsonIgnore
    private String password;

    private String firstname;

    private String lastname;

    private String cin;

    private String mobile;

    private String email;

    private String activationKey;

    private boolean activeAccount;

    private boolean firstTimeConnected;

    private String langKey;

    private String fcmToken;

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if(!(o instanceof UserDTO userDTO)) return false;
        if(!super.equals(o)) return false;
        return Objects.equals(idUser, userDTO.idUser);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), idUser);
    }

    @Override
    public String toString() {
        return "UserDTO{" +
            "idUser=" + idUser +
            ", username='" + username + "'" +
            ", password='" + password + "'" +
            ", firstname='" + firstname + "'" +
            ", lastname='" + lastname + "'" +
            ", cin='" + cin + "'" +
            ", mobile='" + mobile + "'" +
            ", email='" + email + "'" +
            ", activationKey='" + activationKey + "'" +
            ", activeAccount=" + activeAccount +
            ", firstTimeConnected=" + firstTimeConnected +
            ", langKey=" + langKey +
            ", fcmToken=" + fcmToken +
            '}';
    }
}
