package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Admin;
import com.example.demo.repository.AdminRepository;

@Service
public class AdminService {
	
	@Autowired
	public AdminRepository adrepo;
	
	
	public Admin addAdmin(Admin adm) {
		return adrepo.save(adm);
	}
	
	public List<Admin> getAdmin(){
		return adrepo.findAll();
	}
	
	public void deleteAdmin(long id) {
		adrepo.deleteById(id);
	}
	
	public Admin updateAdmin(Admin adm) {
		
		Long id = adm.getId();
		Admin adm1 = adrepo.findById(id).get();
		adm1.setName(adm.getName());
		adm1.setPassword(adm.getPassword());
		return adrepo.save(adm);
		
	}

}
