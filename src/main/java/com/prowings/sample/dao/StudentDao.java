package com.prowings.sample.dao;

import java.util.List;

import com.prowings.sample.model.Student;


public interface StudentDao {

	public void save(Student student);

	public List<Student> findAll();

	public Student findById(int id);

	public void update(Student student);

	public void delete(int id);

}
