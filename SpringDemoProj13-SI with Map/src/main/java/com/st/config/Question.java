package com.st.config;

import java.util.List;
import java.util.Map;

public class Question {
     private int id;
     private String question;
     private Map<String,String> answers;
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getQuestion() {
		return question;
	}

	public void setQuestion(String question) {
		this.question = question;
	}



	public Map<String, String> getAnswers() {
		return answers;
	}

	public void setAnswers(Map<String, String> answers) {
		this.answers = answers;
	}

	@Override
	public String toString() {
		System.out.println("Question id   : "+id);
		System.out.println("Question Name : "+question);
		System.out.println("Answers: ");
		answers.forEach((k,v)->System.out.println("Ans :- "+k+" PostedBy :- "+v));
		//System.out.println(answers);
		return "";
	}
      
     
}
