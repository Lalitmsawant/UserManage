package OrbitAvanya.Tech.Avanya_ERP.Service.User.Impl;

import OrbitAvanya.Tech.Avanya_ERP.Entity.User.Role;
import OrbitAvanya.Tech.Avanya_ERP.Entity.User.User;
import OrbitAvanya.Tech.Avanya_ERP.Repository.User.RoleRepository;
import OrbitAvanya.Tech.Avanya_ERP.Repository.User.UserRepository;
import OrbitAvanya.Tech.Avanya_ERP.Service.User.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Override
    public User createUser(User user) {
        String encodedPassword = passwordEncoder.encode(user.getPasswordHash()); // assuming raw password is set here temporarily
        user.setPasswordHash(encodedPassword);
       return userRepository.save(user);
    }

    @Override
    public Optional<User> getUserById(Integer id) {
        return userRepository.findById(id);
    }
    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User updateUser(Integer id, User updatedUser) {
        return userRepository.findById(id)
                .map(user -> {
                    user.setUsername(updatedUser.getUsername());
                    user.setEmail(updatedUser.getEmail());
                    user.setPhone(updatedUser.getPhone());
                    user.setPasswordHash(updatedUser.getPasswordHash());
                    return userRepository.save(user);
                }).orElseThrow(()-> new RuntimeException("User does not exits"));
    }

    @Override
    public void deleteUser(Integer id) {
        userRepository.deleteById(id);
    }

    //Main Part

    @Override
    public User assignRolesToUser(Integer userId, Set<Integer> roleIds) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Set<Role> roles = new HashSet<>(roleRepository.findAllById(roleIds));
        user.setRoles(roles);
        return userRepository.save(user);
    }
}
