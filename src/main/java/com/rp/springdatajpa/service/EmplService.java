package com.rp.springdatajpa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;

import com.rp.springdatajpa.entity.Employee;
import com.rp.springdatajpa.repo.EmployeeRepo;

@Service
public class EmplService {
	@Autowired
	private EmployeeRepo employeeRepo;
	
	public Employee addEmpl(Employee emp) {
		return employeeRepo.save(emp);
	}

	public Employee findById(int id) {
		// TODO Auto-generated method stub
		Optional<Employee> optional=employeeRepo.findById(id);
		return optional.orElse(null);
	}

	public List<Employee> findAll() {
		// TODO Auto-generated method stub
		return employeeRepo.findAll();
	}

	public Employee updateEmp(int id,Employee emp) {
		// TODO Auto-generated method stub
		if(employeeRepo.findById(id)!=null) {
			return employeeRepo.save(emp);
		}
		return null;
	}

	public boolean deleteEmp(int id) {
	    if (employeeRepo.existsById(id)) {
	        employeeRepo.deleteById(id);
	        return true;
	    }
	    return false;
	}

	public Employee findByEmailandPhone( String email,long phoneNo) {
	    return employeeRepo.findByEmailAndPhoneNo(email, phoneNo);
	}

	public List<Employee> searchByKeyword(String keyword) {
		// TODO Auto-generated method stub
		return employeeRepo.findByNameContaining(keyword);
	}


	
}
