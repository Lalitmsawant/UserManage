package OrbitAvanya.Tech.Avanya_ERP.Service.User;

import OrbitAvanya.Tech.Avanya_ERP.Entity.User.Role;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface RoleService {

    Role createRole(Role role);
    Optional<Role> getRoleById(Integer id);
    List<Role> getAllRoles();
    Role updateRole(Integer id, Role role);
    void deleteRole(Integer id);

    //Main Part

    Role assignPermissionToRole(Integer roleId, Set<Integer> permissionIds);
}
