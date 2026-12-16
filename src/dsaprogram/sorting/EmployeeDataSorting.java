package dsaprogram.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Employee{
	private int empid;
	private String empname;
	private double emp_salary;
	public Employee(int empid, String empname, double emp_salary) {
		super();
		this.empid = empid;
		this.empname = empname;
		this.emp_salary = emp_salary;
	}
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public String getEmpname() {
		return empname;
	}
	public void setEmpname(String empname) {
		this.empname = empname;
	}
	public double getEmp_salary() {
		return emp_salary;
	}
	public void setEmp_salary(double emp_salary) {
		this.emp_salary = emp_salary;
	}
	@Override
	public String toString() {
		return "Employee [empid=" + empid + ", empname=" + empname + ", emp_salary=" + emp_salary + "]";
	}
	
	
	
	
}
public class EmployeeDataSorting {
	public static void main(String[] args) {
		List<Employee> emp = new ArrayList<>(Arrays.asList(
				new Employee(1, "Vikram", 204500),
				new Employee(2, "Arjum", 204500),
				new Employee(3, "Ruban", 204500),
				new Employee(4, "Prithvi", 204500)
				));
		
		for (int i = 0; i < emp.size(); i++) {
			for(int j=0;j<emp.size()-1-i;j++) {
//				Employee v1 = emp.get(j);
//				Employee v2 = emp.get(j+1);
				
				if(emp.get(j).getEmpname().compareTo(emp.get(j+1).getEmpname())>0) {
					Employee t = emp.get(j);
					emp.set(j,emp.get(j+1));
					emp.set(j+1, t);
				}
			}
		}
		System.out.println(emp);
	}
}
