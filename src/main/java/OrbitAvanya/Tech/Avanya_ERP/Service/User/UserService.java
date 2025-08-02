package OrbitAvanya.Tech.Avanya_ERP.Service.User;


import OrbitAvanya.Tech.Avanya_ERP.Entity.User.User;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface UserService {

    User createUser(User user);
    Optional<User> getUserById(Integer id);
    List<User> getAllUsers();
    User updateUser(Integer id, User user);
    void deleteUser(Integer id);

    //Main Part

    User assignRolesToUser(Integer userId, Set<Integer> roleIds);

}
