package com.nt.comps;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@Component("emp")
@PropertySource("classpath:com/nt/common/info.properties")
public class Employee {
	  @Value("${emp.id}")
      private int empno;
	  @Value("${emp.empno}")
      private String name;
	  @Value("${emp.empaddr}")
      private String empaddr;
      
	  
	


	@Override
	public String toString() {
		return "Employee [empno=" + empno + ", name=" + name + ", empaddr=" + empaddr + "]";
	}
      
      
}
