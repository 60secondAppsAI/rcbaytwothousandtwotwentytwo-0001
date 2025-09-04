package com.rcbaytwothousandtwotwentytwo.dao;

import java.util.List;

import com.rcbaytwothousandtwotwentytwo.dao.GenericDAO;
import com.rcbaytwothousandtwotwentytwo.domain.Message;





public interface MessageDAO extends GenericDAO<Message, Integer> {
  
	List<Message> findAll();
	






}


