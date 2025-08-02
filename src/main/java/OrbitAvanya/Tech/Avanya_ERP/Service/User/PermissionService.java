package OrbitAvanya.Tech.Avanya_ERP.Service.User;

import OrbitAvanya.Tech.Avanya_ERP.Entity.User.Permission;
import java.util.Optional;

import java.util.List;

public interface PermissionService {

    Permission createPermission(Permission permission);
    Optional<Permission> getPermissionById(Integer id);
    List<Permission> getAllPermissions();
    Permission updatePermission(Integer id, Permission permission);
    void deletePermission(Integer id);
}
