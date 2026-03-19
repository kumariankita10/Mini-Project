package com.example;

import java.util.ArrayList;
import java.util.List;

public class StudentService {
	private List<Student> list = new ArrayList<>();
	public void addStudent(Student s) {
		list.add(s);
	}
	public void viewStudents() {
		for(Student s : list ) {
			System.out.println(s);
		}
	}
	public void deleteStudent(int id) {
		list.removeIf(s -> s.getId() == id);
	}

}
