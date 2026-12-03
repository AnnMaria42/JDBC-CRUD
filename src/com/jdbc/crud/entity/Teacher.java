package com.jdbc.crud.entity;

public class Teacher {
	private int teacher_id;
	private String teacher_Name;
	private long teacher_Phone;
	private double teacher_salary;
	
	public Teacher(int teacher_id, String teacher_Name, long teacher_Phone, double teacher_salary) {
		this.teacher_id = teacher_id;
		this.teacher_Name = teacher_Name;
		this.teacher_Phone = teacher_Phone;
		this.teacher_salary = teacher_salary;
	}

	public int getTeacher_id() {
		return teacher_id;
	}

	public void setTeacher_id(int teacher_id) {
		this.teacher_id = teacher_id;
	}

	public String getTeacher_Name() {
		return teacher_Name;
	}

	public void setTeacher_Name(String teacher_Name) {
		this.teacher_Name = teacher_Name;
	}

	public long getTeacher_Phone() {
		return teacher_Phone;
	}

	public void setTeacher_Phone(long teacher_Phone) {
		this.teacher_Phone = teacher_Phone;
	}

	public double getTeacher_salary() {
		return teacher_salary;
	}

	public void setTeacher_salary(double teacher_salary) {
		this.teacher_salary = teacher_salary;
	}
	
	public String toString() {
		return "Teacher id : "+teacher_id+" Teacher Name : "+teacher_Name+" Teacher phone : "+teacher_Phone+"Teacher salary : "+teacher_salary;
	}	

}
