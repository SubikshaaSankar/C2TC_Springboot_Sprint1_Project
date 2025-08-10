package com.tnsif.admin1.controller;

import com.tnsif.admin1.entity.Admin1;
import com.tnsif.admin1.service.Admin1Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin1")
public class Admin1Controller {

    @Autowired
    private Admin1Service admin1Service;

    // CREATE (POST)
    @PostMapping("/add")
    public Admin1 createAdmin(@RequestBody Admin1 admin) {
        return admin1Service.saveAdmin(admin);
    }

    // READ ALL (GET)
    @GetMapping("/all")
    public List<Admin1> getAllAdmins() {
        return admin1Service.getAllAdmins();
    }

    // READ ONE (GET)
    @GetMapping("/{id}")
    public Admin1 getAdminById(@PathVariable Long id) {
        return admin1Service.getAdminById(id);
    }

    // UPDATE (PUT)
    @PutMapping("/update/{id}")
    public Admin1 updateAdmin(@PathVariable Long id, @RequestBody Admin1 admin) {
        return admin1Service.updateAdmin(id, admin);
    }

    // DELETE (DELETE)
    @DeleteMapping("/delete/{id}")
    public String deleteAdmin(@PathVariable Long id) {
        return admin1Service.deleteAdmin(id);
    }
}
