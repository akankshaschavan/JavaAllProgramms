package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Student;

@Service
public class StudentServiceImpl implements StudentService {
	private List<Student> students = new ArrayList<>();

	@Override
	public void add(Student s) {

		students.add(s);

	}

	public List<Student> display() {

		return students;
	}

	public Student search(Integer roll) {
		for (Student x : students) {
			if (x.getRoll().equals(roll))
				return x;
		}
		return null;
	}

	public List<Student> searchByClassTeacherName(String classTeacherName) {

		List<Student> result = new ArrayList<>();

		for (Student x : students) {
			if (x.getClassTeacherName().equalsIgnoreCase(classTeacherName)) {
				result.add(x);
			}
		}
		return result;
	}

	public List<Student> searchByDivision(String div) {

		List<Student> list = new ArrayList<>();

		for (Student x : students) {
			if (x.getDiv().equalsIgnoreCase(div)) {

				list.add(x);

			}
		}
		return list;

	}

	public Student delete(Integer roll) {
		Student del = null;
		for (Student x : students) {
			if (x.getRoll().equals(roll)) {
				del = x;
			students.remove(x);
			break;
			}
		}
		return del;

	}

	public void update(Student s, Integer roll) {
		delete(roll);
		add(s);

	}

}
