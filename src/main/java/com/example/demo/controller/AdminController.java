package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Admin;
import com.example.demo.service.AdminService;

@RestController
public class AdminController {
	
	@Autowired
	AdminService adser;
	
	@PostMapping("/addadm")
	public Admin regAdmin(@RequestBody Admin adm) {
		
		return adser.addAdmin(adm); 
		
	}
	
	@GetMapping("/getadm")
	public List<Admin> getAdm(){
		
		return adser.getAdmin();
		
	}
	
	
	@DeleteMapping("/deladm/{id}")
	public void deleteAdm(@PathVariable Long id) {
		
		adser.deleteAdmin(id);
	}
	
	@PutMapping("/updadm")
	public Admin updateAdm(@RequestBody Admin adm) {
		
		return adser.updateAdmin(adm);
		
	}

}
