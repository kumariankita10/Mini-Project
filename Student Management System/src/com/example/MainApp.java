package com.example;

import java.util.Scanner;

public class MainApp {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		StudentService service = new StudentService();

		while (true) {
			System.out.println("1.Add 2.View 3.Delete 4.Exit");
			int ch = sc.nextInt();

			switch (ch) {
			case 1:
				System.out.print("Enter id name age: ");
				service.addStudent(new Student(sc.nextInt(), sc.next(), sc.nextInt()));
				break;
			case 2:
				service.viewStudents();
				break;
			case 3:
				System.out.print("Enter id to delete: ");
				service.deleteStudent(sc.nextInt());
				break;
			case 4:
				System.exit(0);
			}
		}
	}

}
