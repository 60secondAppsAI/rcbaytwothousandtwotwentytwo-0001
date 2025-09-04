package com.rcbaytwothousandtwotwentytwo.dao;

import java.util.List;

import com.rcbaytwothousandtwotwentytwo.dao.GenericDAO;
import com.rcbaytwothousandtwotwentytwo.domain.Bid;





public interface BidDAO extends GenericDAO<Bid, Integer> {
  
	List<Bid> findAll();
	






}


