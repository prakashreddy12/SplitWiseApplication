package com.example.DTO;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Transaction {
	Long senderId;
	Long receiverId;
	int amount;
	public Transaction(Long senderId, Long receiverId, int amount) {
		super();
		this.senderId = senderId;
		this.receiverId = receiverId;
		this.amount = amount;
	}
	
}
