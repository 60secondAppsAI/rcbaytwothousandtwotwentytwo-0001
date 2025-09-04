package com.rcbaytwothousandtwotwentytwo.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.rcbaytwothousandtwotwentytwo.domain.Payment;
import com.rcbaytwothousandtwotwentytwo.dto.PaymentDTO;
import com.rcbaytwothousandtwotwentytwo.dto.PaymentSearchDTO;
import com.rcbaytwothousandtwotwentytwo.dto.PaymentPageDTO;
import com.rcbaytwothousandtwotwentytwo.dto.PaymentConvertCriteriaDTO;
import com.rcbaytwothousandtwotwentytwo.service.GenericService;
import com.rcbaytwothousandtwotwentytwo.dto.common.RequestDTO;
import com.rcbaytwothousandtwotwentytwo.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PaymentService extends GenericService<Payment, Integer> {

	List<Payment> findAll();

	ResultDTO addPayment(PaymentDTO paymentDTO, RequestDTO requestDTO);

	ResultDTO updatePayment(PaymentDTO paymentDTO, RequestDTO requestDTO);

    Page<Payment> getAllPayments(Pageable pageable);

    Page<Payment> getAllPayments(Specification<Payment> spec, Pageable pageable);

	ResponseEntity<PaymentPageDTO> getPayments(PaymentSearchDTO paymentSearchDTO);
	
	List<PaymentDTO> convertPaymentsToPaymentDTOs(List<Payment> payments, PaymentConvertCriteriaDTO convertCriteria);

	PaymentDTO getPaymentDTOById(Integer paymentId);







}





