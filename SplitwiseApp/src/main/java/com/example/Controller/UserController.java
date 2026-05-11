package com.example.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.example.DTO.ResponseStatus;
import com.example.DTO.SettleGroupRequest;
import com.example.DTO.SettleupResponse;
import com.example.DTO.Transaction;
import com.example.Service.UserService;
@Controller
public class UserController {
	 @Autowired
	 UserService userService;

	 SettleupResponse settleUpGroup(SettleGroupRequest requestDTO){
		 SettleupResponse responseDTO = new SettleupResponse();
	     try{
	    	 List<Transaction> transactions = userService.settleUpGroup(requestDTO.getGroupId());
	     }catch(Exception e){
	         responseDTO.setStatus(ResponseStatus.FAILURE);
	         responseDTO.setMesage("Failed to fetch the transactions to settle up the group");
	     }
	     return responseDTO;
	  }
}
