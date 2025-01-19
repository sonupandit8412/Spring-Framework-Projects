package com.nt.comp;

public class AadharDetails {
        private long aadharNo;
        private int  age;
        private long mobileNumber;
		public AadharDetails(long aadharNo, int age, long mobileNumber) {
			System.out.println("AadharDetails : AadharDetails()");
			this.aadharNo = aadharNo;
			this.age = age;
			this.mobileNumber = mobileNumber;
		}
		@Override
		public String toString() {
			return "AadharDetails [aadharNo=" + aadharNo + ", age=" + age + ", mobileNumber=" + mobileNumber + "]";
		}
        
}
