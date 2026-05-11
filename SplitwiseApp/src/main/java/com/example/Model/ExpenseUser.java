package com.example.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@Entity
public class ExpenseUser extends BaseModel{
	@ManyToOne
	private Expense exense;
	@OneToMany
	private User user;
	@Enumerated(EnumType.ORDINAL)
	private ExpenseUserType expenseUserType;
	private int amount;
	public Expense getExense() {
		return exense;
	}
	public void setExense(Expense exense) {
		this.exense = exense;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public ExpenseUserType getExpenseUserType() {
		return expenseUserType;
	}
	public void setExpenseUserType(ExpenseUserType expenseUserType) {
		this.expenseUserType = expenseUserType;
	}
	public int getAmount() {
		return amount;
	}
	public void setAmount(int amount) {
		this.amount = amount;
	}
}
