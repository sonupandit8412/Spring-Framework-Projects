package com.st.config;

import java.util.Iterator;
import java.util.List;

public class Question {
     private int id;
     private String question;
     private List<String> answers;
     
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

	public List<String> getAnswers() {
		return answers;
	}

	public void setAnswers(List<String> answers) {
		this.answers = answers;
	}

	@Override
	public String toString() {
		System.out.println("Id: "+id+" \nQuestion: "+question);
		System.out.println("Answers are : ");
		answers.forEach(System.out::println);
		return "";
	}
}
