package com.example.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class StudentInfo {
	
	  @Id
	  @GeneratedValue
      private int id;
      private String name;
      private String addr;
      private String marks;
	  public StudentInfo() {
		super();
		// TODO Auto-generated constructor stub
	  }
	  public StudentInfo(int id, String name, String addr, String marks) {
		super();
		this.id = id;
		this.name = name;
		this.addr = addr;
		this.marks = marks;
	  }
	  @Override
	  public String toString() {
		return "StudentInfo [id=" + id + ", name=" + name + ", addr=" + addr + ", marks=" + marks + "]";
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
	  public String getAddr() {
		  return addr;
	  }
	  public void setAddr(String addr) {
		  this.addr = addr;
	  }
	  public String getMarks() {
		  return marks;
	  }
	  public void setMarks(String marks) {
		  this.marks = marks;
	  }
      
      
}
