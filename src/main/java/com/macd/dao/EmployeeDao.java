package com.macd.dao;

import java.util.List;

import com.macd.entity.Employee;

public interface EmployeeDao {
	
	int addEmployee(Employee employee);
	Employee getEmpById(int id);
	Employee getEmpByEmail(String email);
	List<Employee> getAllEmployee();
	boolean updateEmployee(int id,Employee newEmp);
	boolean deleteEmpById(int id);
	String[] getAllColumns();
}
