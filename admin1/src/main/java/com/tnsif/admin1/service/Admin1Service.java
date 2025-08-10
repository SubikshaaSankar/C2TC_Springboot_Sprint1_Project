package com.tnsif.admin1.service;

import com.tnsif.admin1.entity.Admin1;
import com.tnsif.admin1.repository.Admin1Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Admin1Service {

    @Autowired
    private Admin1Repository admin1Repository;

    // CREATE
    public Admin1 saveAdmin(Admin1 admin) {
        return admin1Repository.save(admin);
    }

    // READ ALL
    public List<Admin1> getAllAdmins() {
        return admin1Repository.findAll();
    }

    // READ ONE
    public Admin1 getAdminById(Long id) {
        return admin1Repository.findById(id).orElse(null);
    }

    // UPDATE
    public Admin1 updateAdmin(Long id, Admin1 adminDetails) {
        Admin1 existingAdmin = admin1Repository.findById(id).orElse(null);
        if (existingAdmin != null) {
            existingAdmin.setAdminName(adminDetails.getAdminName());
            existingAdmin.setEmail(adminDetails.getEmail());
            existingAdmin.setPhoneNumber(adminDetails.getPhoneNumber());
            existingAdmin.setUsername(adminDetails.getUsername());
            existingAdmin.setPassword(adminDetails.getPassword());
            existingAdmin.setRole(adminDetails.getRole());
            existingAdmin.setDepartment(adminDetails.getDepartment());
            existingAdmin.setAddress(adminDetails.getAddress());
            existingAdmin.setCity(adminDetails.getCity());
            existingAdmin.setCountry(adminDetails.getCountry());
            return admin1Repository.save(existingAdmin);
        }
        return null;
    }

    // DELETE
    public String deleteAdmin(Long id) {
        admin1Repository.deleteById(id);
        return "Admin with ID " + id + " deleted successfully!";
    }
}
