package com.school.School.Entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="schoolsTable")
public class schoolEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String Name;
	private String Email;
	private String Address;
	private String Phone;
	private String City;
	private String State;
	private String Image;

	public schoolEntity() {
		super();
	}
	
	public schoolEntity(String name, String email, String address, String phone, String city, String state,
			String image) {
		super();
		Name = name;
		Email = email;
		Address = address;
		Phone = phone;
		City = city;
		State = state;
		Image = image;
	}

	public schoolEntity(int id, String name, String email, String address, String phone, String city, String state,
			String image) {
		super();
		this.id = id;
		Name = name;
		Email = email;
		Address = address;
		Phone = phone;
		City = city;
		State = state;
		Image = image;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return Name;
	}

	public void setName(String name) {
		Name = name;
	}

	public String getEmail() {
		return Email;
	}

	public void setEmail(String email) {
		Email = email;
	}

	public String getAddress() {
		return Address;
	}

	public void setAddress(String address) {
		Address = address;
	}

	public String getPhone() {
		return Phone;
	}

	public void setPhone(String phone) {
		Phone = phone;
	}

	public String getCity() {
		return City;
	}

	public void setCity(String city) {
		City = city;
	}

	public String getState() {
		return State;
	}

	public void setState(String state) {
		State = state;
	}

	public String getImage() {
		return Image;
	}

	public void setImage(String image) {
		Image = image;
	}

	@Override
	public String toString() {
		return "schoolEntity [id=" + id + ", Name=" + Name + ", Email=" + Email + ", Address=" + Address + ", Phone="
				+ Phone + ", City=" + City + ", State=" + State + ", Image=" + Image + "]";
	}
	
}