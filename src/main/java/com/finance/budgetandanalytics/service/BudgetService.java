package com.finance.budgetandanalytics.service;

import org.springframework.stereotype.Service;

import com.finance.budgetandanalytics.entity.Budget;
import com.finance.budgetandanalytics.repository.BudgetRepository;

@Service
public class BudgetService {

	private final BudgetRepository budgetRepository;

	public BudgetService(BudgetRepository budgetRepository) {
		this.budgetRepository = budgetRepository;
	}
	
	public Budget setBudget(Budget budget) {
		return budgetRepository.save(budget);
	}
	
	public Budget updateSpentAmountBudget(Long userId, Double expenseAmount) {
		Budget budget=budgetRepository.findByUserId(userId);
		
		if(budget!=null) {
		budget.setSpent(budget.getSpent()+expenseAmount);
		return budgetRepository.save(budget);
		}
		
		return null;
	}
	
	public Budget getBudget(Long userId)
	{
		return budgetRepository.findByUserId(userId);
	}
}
