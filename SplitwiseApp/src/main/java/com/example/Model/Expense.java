package com.example.Model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@Entity
public class Expense extends BaseModel{
	private String description;
	private int amount;
	@ManyToOne
	private User createdBy;
	@OneToMany(fetch=FetchType.EAGER, mappedBy="expense")
	private List<ExpenseUser> expenseUsers;
	@ManyToOne
	private Group group;
	@Enumerated(EnumType.ORDINAL)
	private ExpenseType expenseType;
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public int getAmount() {
		return amount;
	}
	public void setAmount(int amount) {
		this.amount = amount;
	}
	public User getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(User createdBy) {
		this.createdBy = createdBy;
	}
	public List<ExpenseUser> getExpenseUsers() {
		return expenseUsers;
	}
	public void setExpenseUsers(List<ExpenseUser> expenseUsers) {
		this.expenseUsers = expenseUsers;
	}
	public Group getGroup() {
		return group;
	}
	public void setGroup(Group group) {
		this.group = group;
	}
	public ExpenseType getExpenseType() {
		return expenseType;
	}
	public void setExpenseType(ExpenseType expenseType) {
		this.expenseType = expenseType;
	}
	
}
