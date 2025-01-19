package com.st.config;

import java.util.List;
import java.util.Map;

public class Question {
    private int id;
    private String name;
    private Map<Answer,User> answers;
    
    public Question() {
    	System.out.println("Default");
    }

	public Question(int id, String name, Map<Answer, User> answers) {
		super();
		this.id = id;
		this.name = name;
		this.answers = answers;
	}

	@Override
	public String toString() {
		System.out.println("Question id: "+id);
		System.out.println("Question Name : "+name);
		System.out.println("Answars:-");
		answers.forEach((k,v)->System.out.println("Ans : "+k+" \nposted by : "+v));
		return "";
	}
    
     
}
