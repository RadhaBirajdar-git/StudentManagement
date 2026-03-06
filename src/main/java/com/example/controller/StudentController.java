package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.StudentInfo;
import com.example.services.StudentService;
@RestController
public class StudentController {
	@Autowired
	public StudentService si;
	   @PostMapping("/to-save-info")
       public StudentInfo saveStudentInfo(@RequestBody StudentInfo stu){
        	StudentInfo saveStudent = si.saveStudent(stu);
        	return saveStudent;
        }
	   @PutMapping("/to-update-info")
	  public StudentInfo updateStudentInfo(@RequestBody StudentInfo stu){
		   StudentInfo updateStudent = si.saveStudent(stu);
		   return updateStudent;
	   }
	   @GetMapping("/to-get-info")
	  public StudentInfo getStudentInfo(@PathVariable int stu) {
		  StudentInfo getStudent = si.getStudent(stu);
		  return getStudent;
	  }
	   @DeleteMapping("/to-delete-info")
	  public void deleteInfo(@PathVariable int stu){
		   si.deleteStudent(stu);
	   }
}
