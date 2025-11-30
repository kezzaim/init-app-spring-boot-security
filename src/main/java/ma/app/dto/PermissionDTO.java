package ma.app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.app.abstraction.AbstractAuditing;
import ma.app.enumeration.Permissions;

import java.util.Objects;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PermissionDTO extends AbstractAuditing {

    private Permissions name;

    private String description;

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if(!(o instanceof PermissionDTO that)) return false;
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
