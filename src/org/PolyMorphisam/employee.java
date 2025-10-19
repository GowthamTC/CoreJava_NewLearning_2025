package org.PolyMorphisam;

// Polymorphisam - Executing Metord in different form
// Methored overloading 

public class employee {
	
	private void empid() {
		System.out.println("PolyMorphisom ");
	}
	
	private void empid(int age) {
		System.out.println(age);
	}
	
	private void empid(String name, int Sno) {
		System.out.println(name+"\n"+Sno);
	}
	
	private void empid(float avg,double salar) {
		System.out.println(avg+"\n"+salar);
	}
	
	public static void main(String[] args) {
		employee e=new employee();
		
		e.empid();
		e.empid(12);
		e.empid(24.654f, 64.954);
	}
	
	
	
	

}
