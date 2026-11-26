package com.example.SpringDataJPA;

import com.example.SpringDataJPA.model.Student;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.Optional;

@SpringBootApplication
public class SpringDataJpaApplication {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(SpringDataJpaApplication.class, args);

		StudentRepo repo = context.getBean(StudentRepo.class);

		Student s1 = context.getBean(Student.class);

		s1.setName("kratika");
		s1.setRollNo(137);
		s1.setMarks(28);

//		repo.save(s1);
//		repo.save(s3);
       System.out.println(repo.findAll());
       System.out.println(repo.findById(129));
       System.out.println(repo);

		System.out.println(repo.findByName("Harshit"));
		System.out.println(repo.findByMarks(28));
		System.out.println(repo.findByMarksGreaterThan(29));

//        Optional<Student> s = repo.findById(104);
//        System.out.println(s.orElse(new Student()));


	}

}
