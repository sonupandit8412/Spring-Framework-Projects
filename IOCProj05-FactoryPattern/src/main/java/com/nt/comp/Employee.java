package com.nt.comp;

public class Employee extends Person{
        private String company;
        private double salary;
		
        
        
		public Employee(String name, String addres, AadharDetails aadhat, String company, double salary) {
			super(name, addres, aadhat);
			System.out.println("Student:: 5-param constructor");
			this.company = company;
			this.salary = salary;
		}



		@Override
		public String toString() {
			return super.toString()+"Employee [company=" + company + ", salary=" + salary + "]";
		}
		
        
}
