package com.example.multipleDBConn;

import com.example.multipleDBConn.Mysql.entity.User;
import com.example.multipleDBConn.Mysql.repository.UserRepo;
import com.example.multipleDBConn.PostgreSQL.entity.College;
import com.example.multipleDBConn.PostgreSQL.repository.CollegeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MultipleDbConnApplication implements CommandLineRunner {

	@Autowired
	private UserRepo userRepo;

	@Autowired
	private CollegeRepo collegeRepo;

	public static void main(String[] args) {
		SpringApplication.run(MultipleDbConnApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		User admin=User.builder()
				.email("abc@gmail.com")
				.password("2134535")
				.username("abc")
				.build();

		User save=userRepo.save(admin);
		System.out.println("user is created : "+save.getId());


		College college= College.builder()
				.collegeName("xyz")
				.collegeAddress("Pune")
				.collegePhone("12345")
				.collegeEmail("xyz@gmail.com")
				.build();

		College save1=collegeRepo.save(college);
		System.out.println("College is created : "+save1.getId());
	}
}
