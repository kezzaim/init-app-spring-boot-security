package ma.app.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.app.abstraction.AbstractAuditing;

import java.io.Serial;
import java.util.Objects;

@Entity
@Table(
    name = "user_app",
    indexes = {
        @Index(name = "idx_user_id_user", columnList = "id_user"),
        @Index(name = "idx_user_mobile", columnList = "mobile"),
        @Index(name = "idx_user_cin", columnList = "cin"),
    },
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_id_user", columnNames = {"id_user"}),
        @UniqueConstraint(name = "uk_user_name", columnNames = {"user_name"}),
        @UniqueConstraint(name = "uk_user_mobile", columnNames = {"mobile"}),
        @UniqueConstraint(name = "uk_user_cin", columnNames = {"cin"}),
    }
)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User extends AbstractAuditing {

    @Serial
    private static final long serialVersionUID = 1000001L;

    @Column(name = "id_user", unique = true)
    private Long idUser;

    @Column(name = "user_name", unique = true, nullable = false)
    private String username;

    @JsonIgnore
    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "user_auth_smart_locker")
    private Long userAuthSmartLocker;

    @Column(name = "firstname", nullable = false)
    private String firstname;

    @Column(name = "lastname", nullable = false)
    private String lastname;

    @Column(name = "cin")
    private String cin;

    @Column(name = "mobile", unique = true, nullable = false)
    private String mobile;

    @Column(name = "email")
    private String email;

    @Column(name = "activation_key")
    private String activationKey;

    @Column(name = "active_account")
    private boolean activeAccount;

    @Column(name = "lang_key")
    private String langKey;

    @Column(name = "fcm_token")
    private String fcmToken;

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if(!(o instanceof User that)) return false;
        return Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }

    @Override
    public String toString() {
        return "User{" +
            "idUser=" + idUser +
            ", username='" + username + '\'' +
            ", password='" + password + '\'' +
            ", userAuthSmartLocker=" + userAuthSmartLocker +
            ", firstname='" + firstname + '\'' +
            ", lastname='" + lastname + '\'' +
            ", cin='" + cin + '\'' +
            ", mobile='" + mobile + '\'' +
            ", email='" + email + '\'' +
            ", activationKey='" + activationKey + '\'' +
            ", activeAccount=" + activeAccount +
            ", langKey='" + langKey + '\'' +
            ", fcmToken='" + fcmToken + '\'' +
            '}';
    }
}
