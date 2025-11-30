package ma.app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.app.abstraction.AbstractAuditing;
import ma.app.entity.Permission;
import ma.app.entity.User;

import java.util.Objects;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserPermissionDTO extends AbstractAuditing {

    private User user;

    private Permission permission;

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if(!(o instanceof UserPermissionDTO that)) return false;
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
