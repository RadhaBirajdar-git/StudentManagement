package com.example.repositry;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.entity.StudentInfo;
@Repository
public interface Student2repo extends JpaRepository<StudentInfo, Integer> {

}
