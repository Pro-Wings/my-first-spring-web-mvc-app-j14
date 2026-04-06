package com.prowings.sample.service;

import java.util.List;

import com.prowings.sample.model.Student;


public interface StudentService {

	public void save(Student s);

	public List<Student> getAll();

	public Student getById(int id);

	public void update(Student s);

	public void delete(int id);

}
