package ma.app.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.app.abstraction.AbstractAuditing;
import ma.app.enumeration.Permissions;

import java.io.Serial;
import java.util.Objects;

@Entity
@Table(
    name = "permission",
    indexes = {
        @Index(name = "idx_permission_name", columnList = "name"),
    },
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_permission_name", columnNames = {"name"}),
    }
)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Permission extends AbstractAuditing {

    @Serial
    private static final long serialVersionUID = 1000000L;

    @Enumerated(EnumType.STRING)
    @Column(name = "name", unique = true, nullable = false)
    private Permissions name;

    @Column(name = "description", nullable = false)
    private String description;

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if(!(o instanceof Permission that)) return false;
        return Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }

    @Override
    public String toString() {
        return "Permission{" +
            "name='" + name + "'" +
            ", description='" + description + "'" +
            '}';
    }
}
