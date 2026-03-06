package com.example.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.StudentInfo;
import com.example.repositry.Student2repo;
import com.example.services.StudentService;
@Service
public class StuentImpl implements StudentService {
	@Autowired
   public  Student2repo sr;
	@Override
	public StudentInfo saveStudent(StudentInfo si) {
		StudentInfo save = sr.save(si);
		return save;
	}

	@Override
	public StudentInfo updateStudent(StudentInfo si) {
		StudentInfo update = sr.save(si);
		return update;
	}

	@Override
	public StudentInfo getStudent(int si) {
		StudentInfo get = sr.getById(si);
		return get;
	}

	@Override
	public void deleteStudent(int si) {
		sr.deleteById(si);
	}

}
