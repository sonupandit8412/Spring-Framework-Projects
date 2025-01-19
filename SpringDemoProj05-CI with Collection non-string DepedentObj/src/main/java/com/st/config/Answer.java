package com.st.config;

public class Answer {
	private String id;
	private String name;
	private String by;
	
      public Answer() {
    	  super();
    	  System.out.println("Answars:: 0-param default constructors");
      }

	public Answer(String id, String name, String by) {
		super();
		this.id = id;
		this.name = name;
		this.by = by;
	}

	@Override
	public String toString() {
		return "Answer [id=" + id + ", Ans=" + name + ", by=" + by + "]";
	}
      
}
