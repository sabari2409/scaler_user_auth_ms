//package com.scaler.auth.assignments_practice.assignment_2;
//
//import com.scaler.auth.assignments_practice.configuration.UserAuthConfiguration;
//import com.scaler.auth.security.models.Privilege;
//import com.scaler.auth.security.models.Role;
//import jakarta.transaction.Transactional;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.ApplicationListener;
//import org.springframework.context.event.ContextRefreshedEvent;
//import org.springframework.stereotype.Component;
//
//import java.util.Arrays;
//import java.util.Collection;
//import java.util.Collections;
//import java.util.List;
//
//@Component
//public class SetupDataLoader implements
//        ApplicationListener<ContextRefreshedEvent> {
//
//    public boolean alreadySetup = false;
//
//    @Autowired
//    public RoleRepository roleRepository;
//
//    @Autowired
//    public PrivilegeRepository privilegeRepository;
//
//    @Autowired
//    private UserAuthConfiguration userAuthConfiguration;
//
//    @Override
//    @Transactional
//    public void onApplicationEvent(ContextRefreshedEvent event) {
//        if (alreadySetup) return;
//
//        // TODO: Create privileges
//        Privilege readPrivilege = createPrivilegeIfNotFound("READ_PRIVILEGE");
//        Privilege writePrivilege = createPrivilegeIfNotFound("WRITE_PRIVILEGE");
//
//        // TODO: Add privileges to ArrayList
//        List<Privilege> adminPrivileges = Arrays.asList(readPrivilege, writePrivilege);
//        List<Privilege> userPrivileges = Collections.singletonList(readPrivilege);
//
//        //TODO: Create Roles
//        createRoleIfNotFound("ROLE_ADMIN", adminPrivileges);
//        createRoleIfNotFound("ROLE_USER", userPrivileges);
//
//    }
//
//    @Transactional
//    public Privilege createPrivilegeIfNotFound(String name) {
//        Privilege privilege = this.privilegeRepository.findByName(name);
//        if (privilege == null) {
//            privilege = new Privilege();
//            privilege.setName(name);
//            this.privilegeRepository.save(privilege);
//        }
//        return privilege;
//    }
//
//    @Transactional
//    public void createRoleIfNotFound(String roleName, Collection<Privilege> privilegeList) {
//        Role role = this.roleRepository.findByName(roleName);
//        if (role == null) {
//            role = new Role();
//            role.setName(roleName);
//            role.setPrivileges(privilegeList);
//            this.roleRepository.save(role);
//        }
//    }
//}