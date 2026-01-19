package com.google.leadicon;

public class Transaction {
	public Long id;
	public Double amount;
	public String type;
	public String category;
	
	
	public Transaction() {
	
	}
	public Transaction(Long id, Double amount, String type, String category) {
		this.id = id;
		this.amount = amount;
		this.type = type;
		this.category = category;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	
	
	
}
