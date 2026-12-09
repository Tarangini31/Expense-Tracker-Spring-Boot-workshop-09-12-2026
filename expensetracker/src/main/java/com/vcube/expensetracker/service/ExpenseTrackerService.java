package com.vcube.expensetracker.service;

import java.util.List;

import com.vcube.expensetracker.model.ExpenseTracker;

public interface ExpenseTrackerService {

	public abstract ExpenseTracker createExpense(ExpenseTracker expenseTracker);
	
	public abstract List<ExpenseTracker> getAllExpenses();
	
	public abstract ExpenseTracker getExpense(Long expenseId);
	
	public abstract List<ExpenseTracker> getExpense(String category);

	public abstract ExpenseTracker updateExpense(ExpenseTracker expenseTracker,Long expenseId);
	
	public abstract void deleteExpense(Long expenseId);

}
