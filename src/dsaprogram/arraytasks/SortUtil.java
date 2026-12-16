package dsaprogram.arraytasks;

import java.util.Comparator;

class Sortbysalary implements Comparator<Employee>{

	@Override
	public int compare(Employee o1, Employee o2) {
		return (int) (o1.getSalary() - o2.getSalary());
	}

	
}

public class SortUtil {
	
}
