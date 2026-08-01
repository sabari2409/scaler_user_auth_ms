//package com.scaler.auth.assignments_practice.services.assignment_3;
//
//import com.scaler.auth.security.models.Privilege;
//import com.scaler.auth.security.models.Role;
//import com.scaler.auth.security.models.User;
//import com.scaler.auth.assignments_practice.assignment_2.RoleRepository;
//import com.scaler.auth.assignments_practice.assignment_2.UserRepository;
//import jakarta.transaction.Transactional;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.MessageSource;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.stereotype.Service;
//
//import java.util.ArrayList;
//import java.util.Collection;
//import java.util.List;
//
//
//@Service("userDetailsService")
//@Transactional
//public class StorageUserDetailsService implements UserDetailsService {
//
//    @Autowired
//    private UserRepository userRepository;
//
//    @Autowired
//    private MessageSource messages;
//
//    @Autowired
//    private RoleRepository roleRepository;
//
//    @Override
//    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
//
//        User user = userRepository.findByEmail(email);
//        if (user == null) throw new UsernameNotFoundException("User not found");
//
//        List<GrantedAuthority> authorities = new ArrayList<>();
//        Collection<Role> roleList = user.getRoles();
//
//        // TODO: Add roles & Privileges to authorities
//        for (Role role : roleList) {
//            authorities.add(new SimpleGrantedAuthority(role.getName()));
//            if (role.getPrivileges() != null) {
//                for (Privilege privilege : role.getPrivileges()) {
//                    authorities.add(new SimpleGrantedAuthority(privilege.getName()));
//                }
//            }
//        }
//        return new org.springframework.security.core.userdetails.User(user.getEmail(), user.getPassword(), authorities);
//    }
//
//    private Collection<? extends GrantedAuthority> getAuthorities(Collection<Role> roles) {
//
//        return getGrantedAuthorities(getPrivileges(roles));
//    }
//
//    private List<String> getPrivileges(Collection<Role> roles) {
//
//        List<String> privileges = new ArrayList<>();
//        List<Privilege> collection = new ArrayList<>();
//        for (Role role : roles) {
//            privileges.add(role.getName());
//            collection.addAll(role.getPrivileges());
//        }
//        for (Privilege item : collection) {
//            privileges.add(item.getName());
//        }
//        return privileges;
//    }
//
//    private List<GrantedAuthority> getGrantedAuthorities(List<String> privileges) {
//        List<GrantedAuthority> authorities = new ArrayList<>();
//        for (String privilege : privileges) {
//            authorities.add(new SimpleGrantedAuthority(privilege));
//        }
//        return authorities;
//    }
//}
