package com.nt.entity;

import java.util.Objects;

public class Doctor {
	private int id;
	private String name;
	private String degree;
	private String experience;
	private String speciality;
	private int age;
	private String availabletime;
	private int fee;
	
	public Doctor() {
	}

	public  Doctor (int id, String name, String degree, String experience, String speciality, int age, String availabletime, int fee) {
		super();
		this.id = id;
		this.name = name;
		this.degree= degree;
		this.experience= experience;
		this.speciality=speciality;
		this.age= age;
		this.availabletime=availabletime;
		this.fee=fee;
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

	public String getDegree() {
		return degree;
	}

	public void setDegree(String degree) {
		this.degree = degree;
	}
	public String getExperience() {
		return experience;
	}

	public void setExperience(String experience) {
		this.experience = experience;
	}
	public String getSpeciality() {
		return speciality;
	}

	public void setSpeciality(String speciality) {
		this.speciality = speciality;
	}
	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}
	public String getAvailabletime() {
		return availabletime;
	}
	public void setAvailabletime(String availabletime) {
		this.availabletime = availabletime;
	}
	
	public int getFee() {
		return fee;
	}

	public void setFee(int fee) {
		this.fee = fee;
	}


	
	

	
	@Override
	public int hashCode() {
		return Objects.hash(id, name,degree,experience,speciality,age,availabletime,fee);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Doctor other = (Doctor) obj;
		return id == other.id &&
				age == other.age &&
				fee == other.fee &&
				Objects.equals(name, other.name) &&
				Objects.equals(degree, other.degree) &&
				Objects.equals(experience, other.experience) &&
				Objects.equals(speciality, other.speciality) &&
				Objects.equals(availabletime, other.availabletime);	}

	@Override
	public String toString() {
		return id+" "+name+" "+degree+" "+experience+""+speciality+""+age+""+availabletime+""+""+fee;
	}

}
