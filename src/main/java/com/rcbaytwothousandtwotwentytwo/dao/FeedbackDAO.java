package com.rcbaytwothousandtwotwentytwo.dao;

import java.util.List;

import com.rcbaytwothousandtwotwentytwo.dao.GenericDAO;
import com.rcbaytwothousandtwotwentytwo.domain.Feedback;





public interface FeedbackDAO extends GenericDAO<Feedback, Integer> {
  
	List<Feedback> findAll();
	






}


