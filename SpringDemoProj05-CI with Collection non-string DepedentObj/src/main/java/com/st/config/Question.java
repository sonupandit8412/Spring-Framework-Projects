package com.st.config;

import java.util.List;

public class Question {
      private int id;
      private String name;
      private List<Answer> answers;
      
      public Question() {
    	  super();
    	  System.out.println("Question :: 0-param default constructor");
      }

	public Question(int id, String name, List<Answer> answers) {
		super();
		this.id = id;
		this.name = name;
		this.answers = answers;
	}

	@Override
	public String toString() {
		System.out.println("Id : "+id+"\nQuestion : "+name);
		answers.stream().forEach(System.out::println);
		return "";
	}
      
      
}
