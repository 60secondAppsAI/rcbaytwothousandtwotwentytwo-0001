package com.rcbaytwothousandtwotwentytwo.dao;

import java.util.List;

import com.rcbaytwothousandtwotwentytwo.dao.GenericDAO;
import com.rcbaytwothousandtwotwentytwo.domain.User;

import java.util.Optional;




public interface UserDAO extends GenericDAO<User, Integer> {
  
	List<User> findAll();
	






}


