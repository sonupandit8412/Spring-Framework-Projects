package com.st.config;

import java.util.List;
import java.util.Map;

public class Question {
     private int id;
     private String name;
     private Map<String,String> answers;
     
     
	public Question(int id, String name, Map<String, String> answers) {
		super();
		this.id = id;
		this.name = name;
		this.answers = answers;
	}


	@Override
	public String toString() {
		System.out.println("Question id   : "+id);
		System.out.println("Question Name : "+name);
		System.out.println("Answers..............");
		answers.forEach((k,v)->System.out.println("Ans :- "+k+" PostedBy :- "+v));
		//System.out.println(answers);
		return "";
	}
      
     
}
