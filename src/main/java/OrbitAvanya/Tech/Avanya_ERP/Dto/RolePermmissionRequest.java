package OrbitAvanya.Tech.Avanya_ERP.Dto;

import java.util.Set;

public class RolePermmissionRequest {

    private Set<Integer> permissionIds;

    public Set<Integer> getPermissionIds() {
        return permissionIds;
    }

    public void setPermissionIds(Set<Integer> permissionIds) {
        this.permissionIds = permissionIds;
    }
}
