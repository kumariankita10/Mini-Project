package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Employee;

public interface EmployeeService {
	public Employee save(Employee e);
	public List<Employee> getAll();
	public void delete(int id);

}
