package dsaprogram.arraytasks;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

class Employee{
	private int id;
	private String name;
	private double salary;
	private String designation;
	private int exp;
	private String location;
	private String gender;
	
	//constructors 
	public Employee() {
		super();
	}
	public Employee(int id, String name, double salary, String designation, int exp, String location, String gender) {
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.designation = designation;
		this.exp = exp;
		this.location = location;
		this.gender = gender;
	}
	
	//getters and setters
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public int getExp() {
		return exp;
	}
	public void setExp(int exp) {
		this.exp = exp;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + ", designation=" + designation
				+ ", exp=" + exp + ", location=" + location + ", gender=" + gender + "]";
	}
	
	
	
	
	
}

public class Mainclass {
	//Column Creation 
	private static final int ID = 0;
	private static final int NAME = 1;
	private static final int SALARY = 2;
	private static final int DESIGNATION = 3;
	private static final int EXP = 4;
	private static final int LOCATION = 5;
	private static final int GENDER = 6;
	
	//2D Array Creation 
	private static String[][] employee =  { { "101", "Asha", "85000", "Java Full Stack Developer", "5", "Hyderabad", "Female" },
			{ "102", "Rahul", "92000", "Backend Developer", "7", "Bengaluru", "Male" },
			{ "103", "Sneha", "98000", "Java Full Stack Developer", "6", "Hyderabad", "Female" },
			{ "104", "Kiran", "76000", "Java Full Stack Developer", "4", "Hyderabad", "Male" },
			{ "105", "Divya", "88000", "QA Engineer", "8", "Chennai", "Female" },
			{ "106", "Arjun", "105000", "Technical Lead", "10", "Pune", "Male" },
			{ "107", "Priya", "91000", "Java Full Stack Developer", "9", "Hyderabad", "Female" }, };
	
	
	// List
	static List<Employee> emp_db = new ArrayList<>();
	
	public static void addDetails() {
		for(int i=0;i<employee.length;i++) {
			emp_db.add(new Employee(Integer.parseInt(employee[i][ID]), 
									employee[i][NAME], 
									Double.parseDouble(employee[i][SALARY]), 
									employee[i][DESIGNATION], 
									Integer.parseInt(employee[i][EXP]),
									employee[i][LOCATION], 
									employee[i][GENDER]));
		}
	}
	
	//sorting
	public static void sortBySalary() {
		emp_db.sort((e1,e2)->Double.compare(e1.getSalary(), e2.getSalary()));
	}
	
	public static void sortByName() {
		emp_db.sort((e1,e2) -> e1.getName().compareTo(e2.getName()));
	}
	
	public static  void highestSalary() {
				
		Optional<Employee> e1 = emp_db.stream().max(Comparator.comparingDouble(Employee::getSalary));
		System.out.println(e1);
	}
	
	
	public static void main(String[] args) {
		// First We Need to Store this Data into list of Employee Class
		addDetails();
		emp_db.forEach(System.out::println);
		
//		System.out.println("================= After the Sorting By Salary===================");
//		sortBySalary();
//		emp_db.forEach(System.out::println);
	
		System.out.println("================= After the Sorting By Name===================");
		sortByName();
		emp_db.forEach(System.out::println);
		
		System.out.println("==========Highest Salary================");
		highestSalary();
	}
	
	
}
