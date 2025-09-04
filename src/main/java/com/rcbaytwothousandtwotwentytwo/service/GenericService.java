package com.rcbaytwothousandtwotwentytwo.service;

import com.rcbaytwothousandtwotwentytwo.dao.GenericDAO;

public interface GenericService<T, ID> {

    abstract GenericDAO<T, ID> getDAO();

    T getById(Integer id) ;

}