package com.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.query.Param;

import com.demo.entity.Student;

public interface StudentService {
	public Student save(Student s);

	public void deleteById(Integer id);

	public Optional findById(Integer id);

	public List<Student> findAll();

	List<Student> findByName(String name);

	public List<Student> findByPercentage(double percentage);

	public List<Student> findByCity(String city);

	public List<Student> findByPercentageLessThan(Double percentage);

	public List<Student> findByPercentageBetween(double low, double high);

	public List<Student> findByNameStartsWith(String name);

	public List<Student> findByNameEndsWith(String name);

	public List<Student> findByNameContains(String name);

	public List<Student> findByIdAndName(int id, String name);

	public List<Student> findByIdOrName(int id, String name);

	public List<Student> findByIdNotLessThan(int id);

	public List<Student> findByNotIdBetween(int a, int b);
	
	public List<Student> findByIdLessThan(int id);
	
	public List<Student> findByIdStudentBetween(int low, int high);
	
	List<Student> searchByAny(String value);



}
