package com.finance.budgetandanalytics.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finance.budgetandanalytics.entity.Budget;
import com.finance.budgetandanalytics.service.BudgetService;

@RestController
@RequestMapping("budgets")
public class BudgetController {

	private final BudgetService budgetService;

	public BudgetController(BudgetService budgetService) {
		this.budgetService = budgetService;
	}
	
	@PostMapping("/set")
	public Budget setBudget(@RequestBody Budget budget) {
		return budgetService.setBudget(budget);
	}
	
	public Budget updateSpentAmount(@PathVariable Long userId,@PathVariable Double amount) {
		return budgetService.updateSpentAmountBudget(userId, amount);
	}
	
	@GetMapping("/{userId}")
	public Budget getBudget(@PathVariable Long userId)
	{
		return budgetService.getBudget(userId);
	}
	
}
