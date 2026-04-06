package com.prowings.sample.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.prowings.sample.dao.StudentDao;
import com.prowings.sample.model.Student;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

	@Autowired
	private StudentDao dao;

	public void save(Student s) {
		System.out.println("---- Student service call for save() ----");
		dao.save(s);
		System.out.println("---- Student service call for save() completed ----");
	}

	public List<Student> getAll() {
		return dao.findAll();
	}

	public Student getById(int id) {
		return dao.findById(id);
	}

	public void update(Student s) {
		dao.update(s);
	}

	public void delete(int id) {
		dao.delete(id);
	}
}
