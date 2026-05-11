package com.example.Strategies;

import java.util.*;

import com.example.DTO.Transaction;

public interface SettleUpStrategy {
	List<Transaction> settleUp(Map<Long, Integer> balanceMap);
}
