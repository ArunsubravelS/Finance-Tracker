package com.finance.budgetandanalytics.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="budgets")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Budget {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Double getMonthlyLimit() {
		return monthlyLimit;
	}

	public void setMonthlyLimit(Double monthlyLimit) {
		this.monthlyLimit = monthlyLimit;
	}

	public Double getSpent() {
		return spent;
	}

	public void setSpent(Double spent) {
		this.spent = spent;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	private Long userId;
	
	@Column(nullable=false)
	private Double monthlyLimit;
	
	private Double spent=0.0;
	
	private String month;

}
