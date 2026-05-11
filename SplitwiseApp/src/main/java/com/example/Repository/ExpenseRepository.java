package com.example.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Model.Expense;

public interface ExpenseRepository extends JpaRepository<Expense, Long>{

}
