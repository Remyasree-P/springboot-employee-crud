package com.rp.springdatajpa.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rp.springdatajpa.entity.Employee;
@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Integer> {

	Employee findByEmailAndPhoneNo(String email, long phoneNo);
	List<Employee> findByNameContaining(String keyword);


}
