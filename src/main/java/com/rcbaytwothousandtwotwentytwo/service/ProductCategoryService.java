package com.rcbaytwothousandtwotwentytwo.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.rcbaytwothousandtwotwentytwo.domain.ProductCategory;
import com.rcbaytwothousandtwotwentytwo.dto.ProductCategoryDTO;
import com.rcbaytwothousandtwotwentytwo.dto.ProductCategorySearchDTO;
import com.rcbaytwothousandtwotwentytwo.dto.ProductCategoryPageDTO;
import com.rcbaytwothousandtwotwentytwo.dto.ProductCategoryConvertCriteriaDTO;
import com.rcbaytwothousandtwotwentytwo.service.GenericService;
import com.rcbaytwothousandtwotwentytwo.dto.common.RequestDTO;
import com.rcbaytwothousandtwotwentytwo.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ProductCategoryService extends GenericService<ProductCategory, Integer> {

	List<ProductCategory> findAll();

	ResultDTO addProductCategory(ProductCategoryDTO productCategoryDTO, RequestDTO requestDTO);

	ResultDTO updateProductCategory(ProductCategoryDTO productCategoryDTO, RequestDTO requestDTO);

    Page<ProductCategory> getAllProductCategorys(Pageable pageable);

    Page<ProductCategory> getAllProductCategorys(Specification<ProductCategory> spec, Pageable pageable);

	ResponseEntity<ProductCategoryPageDTO> getProductCategorys(ProductCategorySearchDTO productCategorySearchDTO);
	
	List<ProductCategoryDTO> convertProductCategorysToProductCategoryDTOs(List<ProductCategory> productCategorys, ProductCategoryConvertCriteriaDTO convertCriteria);

	ProductCategoryDTO getProductCategoryDTOById(Integer productCategoryId);







}





