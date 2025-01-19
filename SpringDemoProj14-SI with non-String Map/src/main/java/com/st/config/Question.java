package com.st.config;

import java.util.List;
import java.util.Map;

public class Question {
   private int id;
   private String question;
   private Map<Answer,User> answers;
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
public Map<Answer, User> getAnswers() {
	return answers;
}
public void setAnswers(Map<Answer, User> answers) {
	this.answers = answers;
}
@Override
public String toString() {
	System.out.println("Question Id: "+id);;
	System.out.println("Question   : "+question);
	answers.forEach((k,v)->System.out.println("Ans: "+k+"\nUser: "+v));
	return "";
}  
}
