package com.st.config;

import java.util.Date;

public class Answer {
	private String id;
	private String answer;
	private Date postedDate;
	
      public Answer() {
    	  super();
    	  System.out.println("Answars:: 0-param default constructors");
      }

	public Answer(String id, String answer, Date postedDate) {
		super();
		this.id = id;
		this.answer = answer;
		this.postedDate = postedDate;
	}

	@Override
	public String toString() {
		return "Answer [id=" + id + ", answer=" + answer + ", postedDate=" + postedDate + "]";
	}
     
}
