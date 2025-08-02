package OrbitAvanya.Tech.Avanya_ERP.Service.User.Impl;

import OrbitAvanya.Tech.Avanya_ERP.Entity.User.Permission;
import OrbitAvanya.Tech.Avanya_ERP.Entity.User.Role;
import OrbitAvanya.Tech.Avanya_ERP.Repository.User.PermissionRepository;
import OrbitAvanya.Tech.Avanya_ERP.Repository.User.RoleRepository;
import OrbitAvanya.Tech.Avanya_ERP.Service.User.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PermissionRepository permissionRepository;


    @Override
    public Role createRole(Role role) {
        return roleRepository.save(role);
    }

    @Override
    public Optional<Role> getRoleById(Integer id) {
        return roleRepository.findById(id);
    }

    @Override
    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    @Override
    public Role updateRole(Integer id, Role updatedRole) {
        return roleRepository.findById(id)
                .map(role -> {
                    role.setRoleName(updatedRole.getRoleName());
                    role.setDescription(updatedRole.getDescription());
                    return roleRepository.save(role);
                }).orElseThrow(() -> new RuntimeException("Role not found"));
    }

    @Override
    public void deleteRole(Integer id) {
        roleRepository.deleteById(id);
    }

    @Override
    public Role assignPermissionToRole(Integer roleId, Set<Integer> permissionIds) {
        Role role = roleRepository.findById(roleId)
                .orElseThrow(()-> new RuntimeException("Role not found"));

        Set<Permission> newPermissions = new HashSet<>(permissionRepository.findAllById(permissionIds));
        role.getPermissions().addAll(newPermissions);
        return roleRepository.save(role);
    }
}
