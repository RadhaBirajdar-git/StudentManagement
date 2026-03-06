package com.example.services;

import com.example.entity.StudentInfo;

public interface StudentService {
       public StudentInfo saveStudent(StudentInfo si);
       public StudentInfo updateStudent(StudentInfo si);
       public StudentInfo getStudent(int si);
       public void deleteStudent(int si);
}
