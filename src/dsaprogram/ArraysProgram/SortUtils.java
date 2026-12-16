package dsaprogram.ArraysProgram;

public class SortUtils {
	// This Method  Only Support  for Employee Class DAta
	public void empSortByName(ODArray obj) {
		for(int i=0;i<obj.length();i++) {
			for(int j=0;j<obj.length()-1-i;j++) {
				Employee e1 = (Employee) obj.get(j);
				Employee e2 = (Employee) obj.get(j+1);
				
				if(e1.getEmpname().compareTo(e2.getEmpname()) > 0) {
					Object t = obj.get(j);
					obj.set(j, obj.get(j+1));
					obj.set(j+1, t);
				}
			}
		}
	}
	
	public void empSortById(ODArray obj) {
		for(int i=0;i<obj.length();i++) {
			for(int j=0;j<obj.length()-1-i;j++) {
				Employee e1 = (Employee) obj.get(j);
				Employee e2 = (Employee) obj.get(j+1);
				
				if(e1.getEmpid()>e2.getEmpid()) {
					Object t = obj.get(j);
					obj.set(j, obj.get(j+1));
					obj.set(j+1, t);
				}
			}
		}
	}
}
