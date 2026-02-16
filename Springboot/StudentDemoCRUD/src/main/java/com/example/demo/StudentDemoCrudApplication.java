package com.example.demo;

import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.example.demo.model.Student;
import com.example.demo.service.StudentService;
import com.example.demo.service.StudentServiceImpl;

@SpringBootApplication
public class StudentDemoCrudApplication {

	private final StudentServiceImpl studentServiceImpl;

	StudentDemoCrudApplication(StudentServiceImpl studentServiceImpl) {
		this.studentServiceImpl = studentServiceImpl;

	}

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(StudentDemoCrudApplication.class, args);

		StudentService ss = context.getBean(StudentService.class);

		List<Student> result;
		Student temp; // object
		Scanner sc = new Scanner(System.in);
		Integer roll;
		String name;
		String classTeacherName;
		String div;
		String course;
		Integer year;
		Float marks;

		while (true) {
			System.out.println("""
					1.Add
					2.Display
					3.Search By Roll
					4.Search By Teacher Name
					5.Search By Division
					6.Delete
					7.Update Student
					8.Exit
					Enter Your choise:
					""");
			int ch = sc.nextInt();

			switch (ch) {

			case 1:
				System.out.println("Enter student Details :");
				System.out.println("Enter Student Roll no :");
				roll = sc.nextInt();
				System.out.println("Enter Student name :");
				name = sc.next();
				System.out.println("Enter Student Year :");
				year = sc.nextInt();

				System.out.println("Enter Student marks :");
				marks = sc.nextFloat();
				System.out.println("Enter Class Teacher Name :");
				classTeacherName = sc.next();
				System.out.println("Enter Course Name :");
				course = sc.next();
				System.out.println("Enetr Student Division :");
				div = sc.next();

				ss.add(new Student( roll,name, year, marks, classTeacherName, course, div));

				break;

			case 2:
				result = ss.display(); // list : result
				result.forEach(System.out::println);
				break;

			case 3:
				System.out.println("Enter Student Roll no :");
				roll = sc.nextInt();
				temp = ss.search(roll);
				if (temp == null)
					System.out.println("NOT FOUND !!");
				else
					System.out.println(temp);
				break;

			case 4:
				System.out.println("Enter Class Teacher Name :");
				classTeacherName = sc.next();

				result = ss.searchByClassTeacherName(classTeacherName);// result : List
				if (result.isEmpty())
					System.out.println("NOT FOUND");
				else
					result.forEach(System.out::println);
				break;

			case 5:
				System.out.println("Enter Division :");
				div = sc.next();
				result = ss.searchByDivision(div);
				if (result.isEmpty()) {
					System.out.println("NOT FOUND !!");
				} else
					result.forEach(System.out::println);
				break;

			case 6:
				System.out.println("Entetr Roll");
				roll = sc.nextInt();
				temp = ss.delete(roll);
				if (temp == null)
					System.out.println("NOT FOUND !!");
				else
					System.out.println("DELETED !!");
				break;

			case 7:
				System.out.println("Enter Roll");
				roll = sc.nextInt();
				System.out.println("Enter Student name :");
				name = sc.next();
				System.out.println("Enter Student Year :");
				year = sc.nextInt();
				System.out.println("Enter Student marks :");
				marks = sc.nextFloat();
				System.out.println("Enter Class Teacher Name :");
				classTeacherName = sc.next();
				System.out.println("Enter Course Name :");
				course = sc.next();
				System.out.println("Enetr Student Division :");
				div = sc.next();
				temp = new Student(roll, name, year, marks, classTeacherName, course, div);
				ss.update(temp, roll);
				break;

			case 8:
				System.exit(0);
				break;

			default:
				System.out.println("INVALID CHOISE !!");

			}
		}

	}

}
