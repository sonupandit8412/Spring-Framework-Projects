package com.st.config;

public class Answer {
	private String id;
	private String ans;
	private String by;
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getAns() {
		return ans;
	}
	public void setAns(String ans) {
		this.ans = ans;
	}
	public String getBy() {
		return by;
	}
	public void setBy(String by) {
		this.by = by;
	}
	@Override
	public String toString() {
		return "Answer [id=" + id + ", ans=" + ans + ", by=" + by + "]";
	}     
}
