package com.example.Service;

//ort java.util.List;
import java.util.*;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.DTO.Transaction;
import com.example.Model.Expense;
import com.example.Model.ExpenseUser;
import com.example.Model.ExpenseUserType;
import com.example.Model.Group;
import com.example.Model.SettleUpStrategyType;
import com.example.Repository.GroupRepository;
import com.example.Repository.UserRepository;
import com.example.Strategies.SettleUpStrategy;
import com.example.Strategies.SettleUpStrategyFactory;

@Service
public class UserService {
	@Autowired
	private UserRepository userRepository;
	private GroupRepository groupRepository;
	public List<Transaction> settleUpGroup(Long groupId){
		Optional<Group> group=groupRepository.findById(groupId);
		if(group.isEmpty()) {
			throw new RuntimeException("Group id not valid");
		}
		Group groupData=group.get();
		List<Expense> expensesList=groupData.getExpenseList();
		
		Map<Long, Integer> balanceMap=new HashMap<>();
		for(Expense expense: expensesList) {
			List<ExpenseUser> expenseUsers = expense.getExpenseUsers();
			for(ExpenseUser expenseUser: expenseUsers) {
				Long userId = expenseUser.getUser().getId();
				balanceMap.putIfAbsent(userId, 0);
				if(expenseUser.getExpenseUserType().equals(ExpenseUserType.PAID)) {
					balanceMap.put(userId, balanceMap.get(userId) + expenseUser.getAmount());
				} else if(expenseUser.getExpenseUserType().equals(ExpenseUserType.HAD_TO_PAY)) {
					balanceMap.put(userId, balanceMap.get(userId) - expenseUser.getAmount());
				}
			}
		}
		
		SettleUpStrategy settleUpStrategy = SettleUpStrategyFactory.getSettleUpStrategy(SettleUpStrategyType.HEAP);
		List<Transaction> transactions = settleUpStrategy.settleUp(balanceMap);
		
		return transactions;
	}
}
