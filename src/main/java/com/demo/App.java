package com.demo;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.demo.entity.Student;
import com.demo.service.StudentService;

@SpringBootApplication
public class App {
	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(App.class, args);

		StudentService ss = context.getBean(StudentService.class);

		/*
		 * Student s = new Student(); s.setId(2); s.setName("DEF"); s.setCity("Mumbai");
		 * s.setPercentage(82.60); System.out.println(ss.save(s));
		 */

		// delete
		// ss.deleteById(2);

		/*
		 * Optional s=ss.findById(1); System.out.println(s);
		 */

		// save students
		/*
		 * Random r = new Random();
		 * 
		 * String[] cities = { "Mumbai", "Pune", "Nagpur", "Nashik", "Thane",
		 * "Navi Mumbai", "Aurangabad", "Solapur", "Kolhapur", "Amravati", "Akola",
		 * "Latur", "Sangli", "Satara", "Jalgaon", "Dhule", "Ahmednagar", "Nanded",
		 * "Parbhani", "Beed", "Ratnagiri", "Chandrapur", "Wardha", "Yavatmal",
		 * "Gondia", "Baramati", "Panvel", "Ichalkaranji", "Osmanabad", "Malegaon" };
		 * 
		 * for (int i = 503; i <= 1500; i++) { Student s = new Student(); StringBuilder
		 * sb = new StringBuilder(); for (int j = 1; j <= 10; j++) { int num =
		 * r.nextInt(26); sb.append((char) (num + 65)); }
		 * 
		 * String city = cities[r.nextInt(cities.length)];
		 * 
		 * s.setName(sb.toString()); s.setCity(city);
		 * s.setPercentage(r.nextDouble(100));
		 * 
		 * Student s1 = ss.save(s); System.out.println(s1); }
		 */

		// find all students

		/*
		 * List<Student> students=ss.findAll();
		 * 
		 * for(Student s:students) { System.out.println(s); }
		 */

		// find by name
		/*
		 * List<Student> studentNames=ss.findByName("CNMDDDXZSU"); for(Student
		 * s:studentNames) { System.out.println(s); }
		 */

		// find by percentage

		/*
		 * List<Student> studentPercentage=ss.findByPercentage(53.97); for(Student
		 * s:studentPercentage) { System.out.println(s); }
		 */

		// find by city
		// List<Student> students=ss.findByCity("Nagpur");

		// find by percentage less than
		// List<Student> students=ss.findByPercentageLessThan(20.0);

		// find by percentage between
		// List<Student> students=ss.findByPercentageBetween(20.0, 30.0);

		// find by name starts with
		// List<Student> students=ss.findByNameStartsWith("BY");

		// find by name ends with
		// List<Student> students=ss.findByNameEndsWith("EE");

		// find by name contains
		// List<Student> students=ss.findByNameContains("DDD");

		// find by id and name
		// List<Student> students=ss.findByIdAndName(87, "BZSAGOHCQH");

		// find by id or name
		// List<Student> students = ss.findByIdOrName(87, "FOBZSSLLEQ");

		// find by id not less than
		// List<Student> students=ss.findByIdNotLessThan(1000);

		// find by id not between
		// List<Student> students=ss.findByNotIdBetween(20, 1400);

		// find by id less than using SQL
		// List<Student> students=ss.findByIdLessThan(10);

		// find by id student between
		// List<Student> students=ss.findByIdStudentBetween(10, 30);

		// search By Any
		List<Student> students = ss.searchByAny("123");

		for (Student s : students) {
			System.out.println(s);
		}
	}
}
