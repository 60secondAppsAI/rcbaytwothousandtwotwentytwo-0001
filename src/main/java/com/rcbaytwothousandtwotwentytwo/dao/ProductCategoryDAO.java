package com.rcbaytwothousandtwotwentytwo.dao;

import java.util.List;

import com.rcbaytwothousandtwotwentytwo.dao.GenericDAO;
import com.rcbaytwothousandtwotwentytwo.domain.ProductCategory;





public interface ProductCategoryDAO extends GenericDAO<ProductCategory, Integer> {
  
	List<ProductCategory> findAll();
	






}


