package com.example.SpringDataJPA;

import com.example.SpringDataJPA.model.Student;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringDataJpaApplication {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(SpringDataJpaApplication.class, args);

		StudentRepo repo = context.getBean(StudentRepo.class);

		Student s1 = context.getBean(Student.class);
		Student s2 = context.getBean(Student.class);
		Student s3 = context.getBean(Student.class);

		s1.setName("Harshhhhh");
		s1.setRollNo(136);
		s1.setMarks(29);

		s2.setName("Harshit");
		s2.setRollNo(130);
		s2.setMarks(19);

		s3.setName("Harshu");
		s3.setRollNo(131);
		s3.setMarks(18);

		repo.save(s2);
		repo.save(s3);
	}

}
