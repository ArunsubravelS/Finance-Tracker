package com.finance.budgetandanalytics.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.finance.budgetandanalytics.entity.Budget;

@Repository
public interface BudgetRepository extends JpaRepository<Budget, Long> {
	
	Budget findByUserId(Long userId);

}
