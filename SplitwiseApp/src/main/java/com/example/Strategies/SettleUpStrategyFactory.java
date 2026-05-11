package com.example.Strategies;

import org.springframework.stereotype.Component;

import com.example.Model.SettleUpStrategyType;

@Component
public class SettleUpStrategyFactory {
	public static SettleUpStrategy getSettleUpStrategy(SettleUpStrategyType type) {
		if(type.equals(SettleUpStrategyType.HEAP)) {
			return new HeapSettleUpStrategy();
		}else {
			throw new RuntimeException("Invalid Settle Up Strategy Type");
		}
	}
}
	
