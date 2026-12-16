package dsaprogram;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;



class Student{
	int id;
	String name;
	int age;
	int marks;
	double cgpa;
	public Student(int id, String name, int age, int marks, double cgpa) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.marks = marks;
		this.cgpa = cgpa;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", age=" + age + ", marks=" + marks + ", cgpa=" + cgpa + "]";
	}
	
}

class Filterbyid implements Comparator<Student>{

	@Override
	public int compare(Student o1, Student o2) {
		return (o1.id > o2.id)? 1:-1;
	}	
}

class FilterbyMark implements Comparator<Student>{

	@Override
	public int compare(Student o1, Student o2) {
		return (o1.marks > o2.marks)? 1:-1;
	}	
}

class FilterbyCGPA implements Comparator<Student>{

	@Override
	public int compare(Student o1, Student o2) {
		return (o1.cgpa > o2.cgpa)? 1:-1;
	}	
}

public class FilterByComparator {
	public static void main(String[] args) {
		List<Student> s1 = new ArrayList<Student>(
				Arrays.asList(
						new Student(1,"arun",20,500,81),
						new Student(2,"varun",20,480,75),
						new Student(4,"vathi",20,470,60),
						new Student(3,"arun",20,510,99)));
		
		//Collections.sort(s1,new Filterbyid());  // filter by id 
		
//		Collections.sort(s1,new FilterbyMark().reversed()); // filter by mark
		
		Collections.sort(s1,new FilterbyCGPA().reversed());

		s1.forEach((e)->{
			System.out.println(e);
		});
	}
}
