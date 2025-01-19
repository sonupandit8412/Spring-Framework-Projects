package com.st.config;

import java.util.Iterator;
import java.util.List;

public class Question {
     private int id;
     private String name;
     private List<String> answers;
     
     
	public Question(int id, String name, List<String> answers) {
		super();
		this.id = id;
		this.name = name;
		this.answers = answers;
	}


	@Override
	public String toString() {
		System.out.println("Id: "+id+"\nName: "+name);
		System.out.println("Answare are : ");
		answers.stream().forEach(System.out::println);
		
		return "";
	}
     
     
}
