package OrbitAvanya.Tech.Avanya_ERP.Repository.User;

import OrbitAvanya.Tech.Avanya_ERP.Entity.User.Permission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PermissionRepository extends JpaRepository<Permission, Integer> {

    Optional<Permission> findByPermissionKey(String permissionKey);
}
