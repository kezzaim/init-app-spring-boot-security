package ma.app.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.app.abstraction.AbstractAuditing;

import java.io.Serial;
import java.util.Objects;

@Entity
@Table(
    name = "user_permission",
    indexes = {
        @Index(name = "idx_user_permission", columnList = "id_user,name"),
    },
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_user_permission", columnNames = {"id_user", "name"}),
    }
)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserPermission extends AbstractAuditing {

    @Serial
    private static final long serialVersionUID = 1000002L;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_user", referencedColumnName = "id_user", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "name", referencedColumnName = "name", nullable = false)
    private Permission permission;

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if(!(o instanceof UserPermission that)) return false;
        return Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }

    @Override
    public String toString() {
        return "UserPermission{" +
            "id=" + getId() +
            ", user=" + user +
            ", permission=" + permission +
            '}';
    }
}
