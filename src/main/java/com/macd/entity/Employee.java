package com.macd.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Employee {
	
	private int id;
	private String name;
	private char gender;
	private float performanceScore;
	private double salaryPa;
	private String email;
	private String password;
	private long mobileNo;
	private boolean isMarried;
	private LocalDate dob;
	private LocalDateTime joinedAt;
	
	public Employee() {}
	
	public Employee(String name, char gender, float performanceScore, double salaryPa, long mobileNo, boolean isMarried,
			LocalDate dob, LocalDateTime joinedAt) {
		super();
		this.name = name;
		this.gender = gender;
		this.performanceScore = performanceScore;
		this.salaryPa = salaryPa;
		this.mobileNo = mobileNo;
		this.isMarried = isMarried;
		this.dob = dob;
		this.joinedAt = joinedAt;
	}
	
	
	public Employee(int id, String name, char gender, float performanceScore, double salaryPa, String email,
			String password, long mobileNo, boolean isMarried, LocalDate dob, LocalDateTime joinedAt) {
		super();
		this.id = id;
		this.name = name;
		this.gender = gender;
		this.performanceScore = performanceScore;
		this.salaryPa = salaryPa;
		this.email = email;
		this.password = password;
		this.mobileNo = mobileNo;
		this.isMarried = isMarried;
		this.dob = dob;
		this.joinedAt = joinedAt;
	}

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public char getGender() {
		return gender;
	}
	public void setGender(char gender) {
		this.gender = gender;
	}
	public float getPerformanceScore() {
		return performanceScore;
	}
	public void setPerformanceScore(float performanceScore) {
		this.performanceScore = performanceScore;
	}
	public double getSalaryPa() {
		return salaryPa;
	}
	public void setSalaryPa(double salaryPa) {
		this.salaryPa = salaryPa;
	}
	public long getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(long mobileNo) {
		this.mobileNo = mobileNo;
	}
	public boolean isMarried() {
		return isMarried;
	}
	public void setMarried(boolean isMarried) {
		this.isMarried = isMarried;
	}
	public LocalDate getDob() {
		return dob;
	}
	public void setDob(LocalDate dob) {
		this.dob = dob;
	}
	public LocalDateTime getJoinedAt() {
		return joinedAt;
	}
	public void setJoinedAt(LocalDateTime joinedAt) {
		this.joinedAt = joinedAt;
	}
	
	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", gender=" + gender + ", performanceScore=" + performanceScore
				+ ", salaryPa=" + salaryPa + ", email=" + email + ", password=" + password + ", mobileNo=" + mobileNo
				+ ", isMarried=" + isMarried + ", dob=" + dob + ", joinedAt=" + joinedAt + "]";
	}
	
	public String getEncryptedPass()
	{
		StringBuilder encryptedPassword=new StringBuilder();
		char[] charArray = password.toCharArray();
		for (char c : charArray) {
			encryptedPassword.append((char)(c-4));
		}
		return encryptedPassword.toString();
	}


	public String getDecryptedPass()
	{
		StringBuilder decryptedPassword=new StringBuilder();
		char[] charArray = password.toCharArray();
		for (char c : charArray) {
			decryptedPassword.append((char)(c+4));
		}
		return decryptedPassword.toString();
	}
	
}
