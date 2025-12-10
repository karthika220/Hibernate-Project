package com.hibernate.project.HibernateClass;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
@Table
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
    @Column
	int mark;
    @Column
	String name;
    @Column
	String email;
    
    public Student() {
		
		// TODO Auto-generated constructor stub
	}
    public Student(int id, int mark, String name, String mail) {
		super();
		this.id = id;
		this.mark = mark;
		this.name = name;
		this.email = mail;
	}
    
	public Student(int mark, String name, String mail) {
		super();
		this.mark = mark;
		this.name = name;
		this.email = mail;
	}
	
	@Override
	public String toString() {
		return "Student [id=" + id + ", mark=" + mark + ", name=" + name + ", mail=" + email + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(id, email, mark, name);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return id == other.id && Objects.equals(email, other.email) && mark == other.mark
				&& Objects.equals(name, other.name);
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getMark() {
		return mark;
	}
	public void setMark(int mark) {
		this.mark = mark;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getMail() {
		return email;
	}
	public void setMail(String mail) {
		this.email = mail;
	}
	

	}


