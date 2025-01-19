package com.nt.beans;

public class Student {
         private int sno;
         private String sname;
         private String sadd;
         private double avg;
         private String course;
         
		public void setSno(int sno) {
			this.sno = sno;
		}
		public void setSname(String sname) {
			this.sname = sname;
		}
		public void setSadd(String sadd) {
			this.sadd = sadd;
		}
		public void setAvg(double avg) {
			this.avg = avg;
		}
		public void setCourse(String course) {
			this.course = course;
		}
		
		@Override
		public String toString() {
			return "Student [sno=" + sno + ", sname=" + sname + ", sadd=" + sadd + ", avg=" + avg + ", course=" + course
					+ "]";
		}
         
		
}
