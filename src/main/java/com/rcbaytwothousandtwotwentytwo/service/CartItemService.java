package com.rcbaytwothousandtwotwentytwo.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.rcbaytwothousandtwotwentytwo.domain.CartItem;
import com.rcbaytwothousandtwotwentytwo.dto.CartItemDTO;
import com.rcbaytwothousandtwotwentytwo.dto.CartItemSearchDTO;
import com.rcbaytwothousandtwotwentytwo.dto.CartItemPageDTO;
import com.rcbaytwothousandtwotwentytwo.dto.CartItemConvertCriteriaDTO;
import com.rcbaytwothousandtwotwentytwo.service.GenericService;
import com.rcbaytwothousandtwotwentytwo.dto.common.RequestDTO;
import com.rcbaytwothousandtwotwentytwo.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CartItemService extends GenericService<CartItem, Integer> {

	List<CartItem> findAll();

	ResultDTO addCartItem(CartItemDTO cartItemDTO, RequestDTO requestDTO);

	ResultDTO updateCartItem(CartItemDTO cartItemDTO, RequestDTO requestDTO);

    Page<CartItem> getAllCartItems(Pageable pageable);

    Page<CartItem> getAllCartItems(Specification<CartItem> spec, Pageable pageable);

	ResponseEntity<CartItemPageDTO> getCartItems(CartItemSearchDTO cartItemSearchDTO);
	
	List<CartItemDTO> convertCartItemsToCartItemDTOs(List<CartItem> cartItems, CartItemConvertCriteriaDTO convertCriteria);

	CartItemDTO getCartItemDTOById(Integer cartItemId);







}





