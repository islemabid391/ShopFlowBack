
package com.example.shopflow.service;

import com.example.shopflow.dto.request.CartItemRequest;
import com.example.shopflow.dto.response.CartResponseDto;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@Transactional

public interface CartService {


  CartResponseDto getCart(String email) ;

  CartResponseDto addItem(String email, CartItemRequest req) ;
  CartResponseDto updateItem(String email, Long itemId, int quantite) ;
  CartResponseDto removeItem(String email, Long itemId) ;
  CartResponseDto applyCoupon(String email, String code) ;
  CartResponseDto removeCoupon(String email);
}




