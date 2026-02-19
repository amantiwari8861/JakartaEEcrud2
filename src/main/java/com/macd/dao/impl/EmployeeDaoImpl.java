package com.macd.dao.impl;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.macd.dao.EmployeeDao;
import com.macd.entity.Employee;
import com.macd.util.ConnectionFactory;
import com.macd.util.PasswordUtil;

public class EmployeeDaoImpl implements EmployeeDao {

	private static boolean isTableCreated;
	private String[] COLUMNS;
	static {
		isTableCreated = false;
	}
	

	public EmployeeDaoImpl() {
		if (!isTableCreated)
			createMySqltable();
	}

	private void createMySqltable() {

		try (Connection con = ConnectionFactory.getMySqlConnection(); Statement st = con.createStatement();) {
			st.execute("""
					create table if not exists Employees
					(
						id int primary key auto_increment,
						name varchar(50) not null,
						gender char(1),
						performance_score float,
						salary_pa decimal(9,2),
						mobile_no bigint not null,
						is_married boolean,
						dob date,
						joined_at datetime default current_timestamp,
						email varchar(50) unique not null,
						password varchar(255) not null
					);
					""");
			isTableCreated = true;
//			System.out.println("Table created or Already Exists in DB!");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public int addEmployee(Employee employee) {

		int empId = -1;
		String query = """
				insert into Employees(name,gender,performance_score,salary_pa,mobile_no,is_married,dob,joined_at,email,password) values(?,?,?,?,?,?,?,?,?,?);
				""";
		try (Connection con = ConnectionFactory.getMySqlConnection();
				PreparedStatement ps = con.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS);) {
			ps.setString(1, employee.getName());
			ps.setString(2, String.valueOf(employee.getGender()));
			ps.setFloat(3, employee.getPerformanceScore());
			ps.setDouble(4, employee.getSalaryPa());
			ps.setLong(5, employee.getMobileNo());
			ps.setBoolean(6, employee.isMarried());
			ps.setDate(7, Date.valueOf(employee.getDob()));
			ps.setTimestamp(8, Timestamp.valueOf(employee.getJoinedAt()));
			ps.setString(9, employee.getEmail());
			ps.setString(10, PasswordUtil.hash(employee.getPassword()));

			System.out.println(ps);
			ps.executeUpdate();
			ResultSet rs = ps.getGeneratedKeys();
			if(rs.next())
				empId=rs.getInt(1);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return empId;
	}

	@Override
	public Employee getEmpById(int id) {
		Employee employee=null;
		try (Connection con = ConnectionFactory.getMySqlConnection(); 
				Statement st = con.createStatement();) 
		{
			ResultSet rs = st.executeQuery("select * from employees where id= " + id);
			if (rs.next()) {
				employee = new Employee();
				employee.setId(rs.getInt(1));
				employee.setName(rs.getString(2));
				employee.setGender(rs.getString(3).charAt(0));
				employee.setPerformanceScore(rs.getFloat(4));
				employee.setSalaryPa(rs.getDouble(5));
				employee.setMobileNo(rs.getLong(6));
				employee.setMarried(rs.getBoolean(7));
				employee.setDob(rs.getDate(8).toLocalDate());// java.sql.Date -> java.time.LocalDate
				employee.setJoinedAt(rs.getTimestamp(9).toLocalDateTime());
				employee.setEmail(rs.getString(10));
//				employee.setPassword(rs.getString(11));

			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return employee;
	}

	@Override
	public List<Employee> getAllEmployee() {
		
		List<Employee> empList=null; 
		try (Connection con = ConnectionFactory.getMySqlConnection(); 
				Statement st = con.createStatement();) 
		{
			ResultSet rs = st.executeQuery("select * from employees;");
			empList=new ArrayList<Employee>();
			while (rs.next()) {
				Employee employee = new Employee();
				employee.setId(rs.getInt(1));
				employee.setName(rs.getString(2));
				employee.setGender(rs.getString(3).charAt(0));
				employee.setPerformanceScore(rs.getFloat(4));
				employee.setSalaryPa(rs.getDouble(5));
				employee.setMobileNo(rs.getLong(6));
				employee.setMarried(rs.getBoolean(7));
				employee.setDob(rs.getDate(8).toLocalDate());// java.sql.Date -> java.time.LocalDate
				employee.setJoinedAt(rs.getTimestamp(9).toLocalDateTime());
				employee.setEmail(rs.getString(10));
				employee.setPassword(rs.getString(11));
				empList.add(employee);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return empList;
	}

	@Override
	public boolean updateEmployee(int id, Employee newEmp) {
		String query = """
				update Employees set name=?,gender=?,performance_score=?,salary_pa=?,mobile_no=?,is_married=?,dob=?,joined_at=? where id=?;
				""";
		try (Connection con = ConnectionFactory.getMySqlConnection();
				PreparedStatement ps = con.prepareStatement(query);) {
			ps.setString(1, newEmp.getName());
			ps.setString(2, String.valueOf(newEmp.getGender()));
			ps.setFloat(3, newEmp.getPerformanceScore());
			ps.setDouble(4, newEmp.getSalaryPa());
			ps.setLong(5, newEmp.getMobileNo());
			ps.setBoolean(6, newEmp.isMarried());
			ps.setDate(7, Date.valueOf(newEmp.getDob()));
			ps.setTimestamp(8, Timestamp.valueOf(newEmp.getJoinedAt()));
			ps.setInt(9, id);
			System.out.println(ps);
			return ps.executeUpdate() > 0 ? true : false; // DML -> executeUpdate() DQL -> executeQuery DDL -> execute
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean deleteEmpById(int id) {
		String query = """
				delete from Employees where id=?;
				""";
		try (Connection con = ConnectionFactory.getMySqlConnection();
				PreparedStatement ps = con.prepareStatement(query);) {
			ps.setInt(1, id);
			System.out.println(ps);
			return ps.executeUpdate() > 0 ? true : false; // DML -> executeUpdate() DQL -> executeQuery DDL -> execute
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public String[] getAllColumns() {
		if(COLUMNS==null)
		{
			try (Connection con = ConnectionFactory.getMySqlConnection();
					PreparedStatement ps = con.prepareStatement("select * from employees limit 1;");) {
				
				ResultSet rs = ps.executeQuery();
				ResultSetMetaData rsmd = rs.getMetaData();
				COLUMNS=new String[rsmd.getColumnCount()];
				for (int i = 0; i < COLUMNS.length; i++) {
					COLUMNS[i]=rsmd.getColumnName(i+1);
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return COLUMNS;
	}

	@Override
	public Employee getEmpByEmail(String email) {
		Employee employee=null;
		try (Connection con = ConnectionFactory.getMySqlConnection(); 
				PreparedStatement ps = con.prepareStatement("select * from employees where email=?; ")) 
		{
			ps.setString(1, email);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				employee = new Employee();
				employee.setId(rs.getInt(1));
				employee.setName(rs.getString(2));
				employee.setGender(rs.getString(3).charAt(0));
				employee.setPerformanceScore(rs.getFloat(4));
				employee.setSalaryPa(rs.getDouble(5));
				employee.setMobileNo(rs.getLong(6));
				employee.setMarried(rs.getBoolean(7));
				employee.setDob(rs.getDate(8).toLocalDate());// java.sql.Date -> java.time.LocalDate
				employee.setJoinedAt(rs.getTimestamp(9).toLocalDateTime());
				employee.setEmail(rs.getString(10));
				employee.setPassword(rs.getString(11));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return employee;
	}

}
