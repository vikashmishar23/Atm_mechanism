package com.atm.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.atm.dto.DepositRequest;
import com.atm.entity.Atm_machine;
import com.atm.service.ATMService;


@RestController
@RequestMapping("/atm")
public class ATMController {
	    @Autowired
	    private ATMService service;
	    
	 // 💰 Deposit API
	    @PostMapping("/deposit")
	    public Atm_machine deposit(@RequestBody DepositRequest request) {
	        return service.deposit(request);
	    }

	    // 💳 Withdraw API
	    @PostMapping("/withdraw")
	    public Map<Integer, Integer> withdraw(@RequestParam int amount) {
	        return service.withdraw(amount);
	    }

	    // 📊 Check Status
	    @GetMapping("/status")
	    public Atm_machine getStatus() {
	        return service.getStatus();
	  }
}
