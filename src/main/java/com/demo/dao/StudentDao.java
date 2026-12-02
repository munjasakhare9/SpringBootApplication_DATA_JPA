package com.demo.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.demo.entity.Student;

@Repository
public interface StudentDao extends JpaRepository<Student, Integer> {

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

	@Query(value = "from Student where not id < :a")
	public List<Student> findByIdNotLessThan(@Param("a") int id);

	@Query(value = "from Student where id not between :a and :b")
	public List<Student> findByNotIdBetween(@Param("a") int a, @Param("b") int b);

	@Query(value = "select id, name, city, percentage from Student where id < ?1", nativeQuery = true)
	public List<Student> findByIdLessThan(int id);

	@Query(value = "select id, name, city , percentage from Student where id between ?1 and ?2", nativeQuery = true)
	public List<Student> findByIdStudentBetween(int low, int high);

	@Query(value = "select id, name, city, percentage from Student where id like %?1% or name like %?1% or city like %?1% or percentage like %?1%", nativeQuery = true)
	List<Student> searchByAny(String value);

}
