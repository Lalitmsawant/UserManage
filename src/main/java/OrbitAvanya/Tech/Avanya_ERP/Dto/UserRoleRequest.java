package OrbitAvanya.Tech.Avanya_ERP.Dto;

import java.util.Set;

public class UserRoleRequest {

    private Set<Integer> roleIds;

    public Set<Integer> getRoleIds() {
        return roleIds;
    }

    public void setRoleIds(Set<Integer> roleIds) {
        this.roleIds = roleIds;
    }
}
