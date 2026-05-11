package com.example.Strategies;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

import org.springframework.stereotype.Component;
import com.example.DTO.Transaction;

class Pair implements Comparable<Pair>{
	long userId;
	int amount;
	Pair(long userId, int amount){
		this.userId = userId;
		this.amount = amount;
	}
	@Override
	public int compareTo(Pair o) {
		//return this.amount - o.amount;
		return Integer.compare(this.amount, o.amount);
	}
}

@Component
public class HeapSettleUpStrategy implements SettleUpStrategy {

	@Override
	public List<Transaction> settleUp(Map<Long, Integer> balanceMap) {
		// TODO Auto-generated method stub
		PriorityQueue<Pair> receivers = new PriorityQueue<>();
		PriorityQueue<Pair> givers = new PriorityQueue<>();
		for(Map.Entry<Long, Integer> entry: balanceMap.entrySet()) {
			if(entry.getValue() > 0) {
				receivers.add(new Pair(entry.getKey(), entry.getValue()));
			}else {
				givers.add(new Pair(entry.getKey(), -1*entry.getValue()));
			}
		}
		List<Transaction> transactions = new ArrayList<>();
		while(receivers.size() > 0 && givers.size() > 0) {
			Pair giver = givers.poll();
			Pair receiver = receivers.poll();
			if(giver.amount > receiver.amount) {
				transactions.add(new Transaction(giver.userId, receiver.userId, receiver.amount));
				givers.add(new Pair(giver.userId, giver.amount - receiver.amount));
			}else if(giver.amount < receiver.amount) {
				transactions.add(new Transaction(giver.userId, receiver.userId, giver.amount));
				receivers.add(new Pair(receiver.userId, receiver.amount - giver.amount));
			}
		}
		return transactions;
	}

}
