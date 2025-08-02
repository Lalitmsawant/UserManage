package OrbitAvanya.Tech.Avanya_ERP.Service.User.Impl;

import OrbitAvanya.Tech.Avanya_ERP.Configuration.Security.CustomUserDetails;
import OrbitAvanya.Tech.Avanya_ERP.Entity.User.User;
import OrbitAvanya.Tech.Avanya_ERP.Repository.User.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
                .orElseThrow(()-> new RuntimeException("User not found...!"));
        return new CustomUserDetails(user);
    }
}
