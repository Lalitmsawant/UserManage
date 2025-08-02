package OrbitAvanya.Tech.Avanya_ERP.Configuration.Security;

import OrbitAvanya.Tech.Avanya_ERP.Entity.User.Permission;
import OrbitAvanya.Tech.Avanya_ERP.Entity.User.Role;
import OrbitAvanya.Tech.Avanya_ERP.Entity.User.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class CustomUserDetails implements UserDetails {

    @Autowired
    private User user;

    public CustomUserDetails(User user) {
        this.user = user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        Set<GrantedAuthority> authorities = new HashSet<>();

        for(Role role : user.getRoles())
        {
            authorities.add(new SimpleGrantedAuthority("ROLE_"+role.getRoleName()));
            for(Permission permission : role.getPermissions())
            {
                authorities.add(new SimpleGrantedAuthority(permission.getPermissionKey()));
            }
        }
        return authorities;
    }

    @Override
    public String getPassword() {
        return  user.getPasswordHash();
    }

    @Override
    public String getUsername() {
        return user.getUsername();
    }

    @Override public boolean isAccountNonExpired() { return true; }
    @Override public boolean isAccountNonLocked() { return true; }
    @Override public boolean isCredentialsNonExpired() { return true; }
    @Override public boolean isEnabled() { return true; }

    public User getUser() { return user; }
}
