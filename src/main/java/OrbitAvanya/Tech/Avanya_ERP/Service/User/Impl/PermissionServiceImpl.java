package OrbitAvanya.Tech.Avanya_ERP.Service.User.Impl;

import OrbitAvanya.Tech.Avanya_ERP.Entity.User.Permission;
import OrbitAvanya.Tech.Avanya_ERP.Repository.User.PermissionRepository;
import OrbitAvanya.Tech.Avanya_ERP.Service.User.PermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PermissionServiceImpl implements PermissionService {

    @Autowired
    private PermissionRepository permissionRepository;

    @Override
    public Permission createPermission(Permission permission) {
        return permissionRepository.save(permission);
    }

    @Override
    public Optional<Permission> getPermissionById(Integer id) {
        return permissionRepository.findById(id);
    }

    @Override
    public List<Permission> getAllPermissions() {
        return permissionRepository.findAll();
    }

    @Override
    public Permission updatePermission(Integer id, Permission updatedPermission) {
        return permissionRepository.findById(id)
                .map(permission -> {
                    permission.setPermissionKey(updatedPermission.getPermissionKey());
                    permission.setDescription(updatedPermission.getDescription());
                    return permissionRepository.save(permission);
                }).orElseThrow(() -> new RuntimeException("Permission not found"));
    }

    @Override
    public void deletePermission(Integer id) {
        permissionRepository.deleteById(id);
    }
}
