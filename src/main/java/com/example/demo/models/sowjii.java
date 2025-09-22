package com.example.demo.models;

import jakarta.persistence.Entity;

@Entity

public class sowjii {
	@Id
	@GeneratedValue()
	private int id;
	@Size(min = 4,max = 15)
	private String firstname;
	@Size(min = 4,max = 15)
	@Email
	private String email;
	@Size(min = 8,max = 15)
	private String password;
	private String lastname;
	public int getId() {
		return id;
	}
	public sowjii() {
		super();
		// TODO Auto-generated constructor stub
	}
	public sowjii(int id, String firstname, String email, String password, String lastname) {
		super();
		this.id = id;
		this.firstname = firstname;
		this.email = email;
		this.password = password;
		this.lastname = lastname;
	}
	public String getFirstname() {
		return firstname;
	}
	public void setFirstname(String firstname) {
		this.firstname = firstname;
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
	public String getLastname() {
		return lastname;
	}
	public void setLastname(String lastname) {
		this.lastname = lastname;
	}
	public void setId(int id) {
		this.id = id;
	}
	

}
