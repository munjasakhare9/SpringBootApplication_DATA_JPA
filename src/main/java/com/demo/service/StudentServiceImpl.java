package com.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.dao.StudentDao;
import com.demo.entity.Student;

@Service
public class StudentServiceImpl implements StudentService {

	@Autowired
	private StudentDao sd;

	@Override
	public Student save(Student s) {
		return sd.save(s);
	}

	@Override
	public void deleteById(Integer id) {
		sd.deleteById(id);
	}

	@Override
	public Optional findById(Integer id) {
		return sd.findById(id);
	}

	@Override
	public List<Student> findAll() {
		return sd.findAll();
	}

	public List<Student> findByName(String name) {
		return sd.findByName(name);
	}

	public List<Student> findByPercentage(double percentage) {
		return sd.findByPercentage(percentage);
	}

	@Override
	public List<Student> findByCity(String city) {
		return sd.findByCity(city);
	}

	@Override
	public List<Student> findByPercentageLessThan(Double percentage) {
		return sd.findByPercentageLessThan(percentage);
	}

	@Override
	public List<Student> findByPercentageBetween(double low, double high) {
		return sd.findByPercentageBetween(low, high);
	}

	@Override
	public List<Student> findByNameStartsWith(String name) {
		return sd.findByNameStartsWith(name);
	}

	@Override
	public List<Student> findByNameEndsWith(String name) {
		return sd.findByNameEndsWith(name);
	}

	@Override
	public List<Student> findByNameContains(String name) {
		return sd.findByNameContains(name);
	}

	@Override
	public List<Student> findByIdAndName(int id, String name) {
		return sd.findByIdAndName(id, name);
	}

	@Override
	public List<Student> findByIdOrName(int id, String name) {
		return sd.findByIdOrName(id, name);
	}

	@Override
	public List<Student> findByIdNotLessThan(int id) {
		return sd.findByIdNotLessThan(id);
	}

	@Override
	public List<Student> findByNotIdBetween(int a, int b) {
		return sd.findByNotIdBetween(a, b);
	}

	@Override
	public List<Student> findByIdLessThan(int id) {
		return sd.findByIdLessThan(id);
	}

	@Override
	public List<Student> findByIdStudentBetween(int low, int high) {
		return sd.findByIdStudentBetween(low, high);
	}

	@Override
	public List<Student> searchByAny(String value) {
		return sd.searchByAny(value);
	}

}
