package com.rcbaytwothousandtwotwentytwo.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.rcbaytwothousandtwotwentytwo.domain.Review;
import com.rcbaytwothousandtwotwentytwo.dto.ReviewDTO;
import com.rcbaytwothousandtwotwentytwo.dto.ReviewSearchDTO;
import com.rcbaytwothousandtwotwentytwo.dto.ReviewPageDTO;
import com.rcbaytwothousandtwotwentytwo.dto.ReviewConvertCriteriaDTO;
import com.rcbaytwothousandtwotwentytwo.service.GenericService;
import com.rcbaytwothousandtwotwentytwo.dto.common.RequestDTO;
import com.rcbaytwothousandtwotwentytwo.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ReviewService extends GenericService<Review, Integer> {

	List<Review> findAll();

	ResultDTO addReview(ReviewDTO reviewDTO, RequestDTO requestDTO);

	ResultDTO updateReview(ReviewDTO reviewDTO, RequestDTO requestDTO);

    Page<Review> getAllReviews(Pageable pageable);

    Page<Review> getAllReviews(Specification<Review> spec, Pageable pageable);

	ResponseEntity<ReviewPageDTO> getReviews(ReviewSearchDTO reviewSearchDTO);
	
	List<ReviewDTO> convertReviewsToReviewDTOs(List<Review> reviews, ReviewConvertCriteriaDTO convertCriteria);

	ReviewDTO getReviewDTOById(Integer reviewId);







}





