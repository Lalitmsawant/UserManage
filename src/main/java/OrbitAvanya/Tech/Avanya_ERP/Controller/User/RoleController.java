package OrbitAvanya.Tech.Avanya_ERP.Controller.User;

import OrbitAvanya.Tech.Avanya_ERP.Dto.RolePermmissionRequest;
import OrbitAvanya.Tech.Avanya_ERP.Entity.User.Role;
import OrbitAvanya.Tech.Avanya_ERP.Service.User.Impl.RoleServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    @Autowired
    private RoleServiceImpl roleService;

    @PostMapping("/create")
    @PreAuthorize("hasAuthority('role:create')")
    public ResponseEntity<Role> createRole(@RequestBody Role role){
        return ResponseEntity.ok(roleService.createRole(role));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('role:read')")
    public ResponseEntity<Role> getRole(@PathVariable Integer id){
        return roleService.getRoleById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/all")
    @PreAuthorize("hasAuthority('role:read_all')")
    public ResponseEntity<List<Role>> getAllRoles(){
        return ResponseEntity.ok(roleService.getAllRoles());
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('role:update')")
    public ResponseEntity<Role> updateRole(@PathVariable Integer id, @RequestBody Role role){
        try {
            Role updated = roleService.updateRole(id, role);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('role:delete')")
    public ResponseEntity<Void> deleteRole(@PathVariable Integer id){
        roleService.deleteRole(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{role_Id}/assign-permissions")
//    @PreAuthorize("hasAuthority('role:assign_permissions')")
    public ResponseEntity<Role> assingPermissions(@PathVariable Integer role_Id, @RequestBody RolePermmissionRequest request){
        try {
            Role updatedRole = roleService.assignPermissionToRole(role_Id, request.getPermissionIds());
            return ResponseEntity.ok(updatedRole);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(null);
        }
    }
}
