package dsaprogram.ArraysProgram;



class ODArray{
	private Object[] emp_db;
	int index = 0;
	
	//Array Creation
	public ODArray(int size) {
		emp_db = new Object[size];
		
	}
	
	//length
	public int length() {
		return emp_db.length;
	}
	
	//traverse
	public void traversal() {
		for(int i=0;i<emp_db.length;i++) {
			System.out.println(emp_db[i]+" ");
		}
	}
	
	
	// add value
	
	public void add(Object obj) {
		if(index<emp_db.length) {
			emp_db[index++] = obj;
		}
		else {
			System.out.println("Array is Full");
		}
	}
	public void set(int idx,Object obj) {
		if(idx < emp_db.length) {
			emp_db[idx] = obj;
		}
	}
	
	//delete value
	public Object get(int idx) {
		return emp_db[idx];
	}
	
}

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



public class Task1{
	public static void main(String[] args) 
		
	{
		SortUtils sort = new SortUtils();
		ODArray arr = new ODArray(5);
		
		arr.add(new Employee(1, "Vikram", 204500));
		arr.add(new Employee(2, "Akash", 204500));
		arr.add(new Employee(4, "Ragul", 204500));
		arr.add(new Employee(5, "Kishore", 204500));
		arr.add(new Employee(3, "Manguni", 204500));
		
		arr.traversal();
		System.out.println();
		System.out.println("============================");
		System.out.println();
		//sort by Name
		sort.empSortByName(arr);
		
		arr.traversal();
		
		System.out.println();
		System.out.println("============================");
		System.out.println();
		//sort by ID
		sort.empSortById(arr);
		
		arr.traversal();
		
		
		
	}

}
