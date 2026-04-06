package com.prowings.sample.dao;

import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.prowings.sample.model.Student;

@Repository
public class StudentDaoImpl implements StudentDao {

	@Autowired
	private SessionFactory sessionFactory;

	public void save(Student student) {
		sessionFactory.getCurrentSession().persist(student);
	}

	public List<Student> findAll() {
		
		 return sessionFactory.getCurrentSession()
			        .createQuery(
			            "select distinct s from Student s left join fetch s.subjects",
			            Student.class
			        )
			        .list();
	}

	public Student findById(int id) {
		return sessionFactory.getCurrentSession().get(Student.class, id);
	}

	public void update(Student student) {
		sessionFactory.getCurrentSession().update(student);
	}

	public void delete(int id) {
		Student s = findById(id);
		sessionFactory.getCurrentSession().delete(s);
	}

}
