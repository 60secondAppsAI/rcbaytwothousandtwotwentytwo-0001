package com.rcbaytwothousandtwotwentytwo.dao;

import java.util.List;

import com.rcbaytwothousandtwotwentytwo.dao.GenericDAO;
import com.rcbaytwothousandtwotwentytwo.domain.Transaction;





public interface TransactionDAO extends GenericDAO<Transaction, Integer> {
  
	List<Transaction> findAll();
	






}


