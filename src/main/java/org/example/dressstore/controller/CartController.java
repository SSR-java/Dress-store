package org.example.dressstore.controller;

import org.example.dressstore.controller.dto.AddToCartRequestDto;
import org.example.dressstore.controller.dto.CartInfoResponseDto;
import org.example.dressstore.domains.Cart;
import org.example.dressstore.services.CartService;
import org.example.dressstore.validator.RequestValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/cart")
public class CartController {

    @Autowired
    CartService cartService;

    @Autowired
    RequestValidator requestValidator;

    @PreAuthorize("hasRole('USER')")
    @PostMapping
    public ResponseEntity<?> addProductToCart(@RequestBody AddToCartRequestDto dto){
        Cart cart = requestValidator.getValidCartRequest(dto);
        cartService.addToCart(cart);
        return ResponseEntity.ok().body("Product added to cart successfully");
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping
    public ResponseEntity<?> getCartInfo(@RequestParam Integer userId) {
        return cartService.getProductInfo(userId)
                .map(cartList -> {
                    // Map your Cart entities to CartInfoResponseDto
                    List<CartInfoResponseDto> dtos = cartList.stream()
                            .map(cart -> mapToDto(cart))
                            .toList();
                    return ResponseEntity.ok(dtos);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Helper method or use a library like ModelMapper/MapStruct
    private CartInfoResponseDto mapToDto(Cart cart) {
        CartInfoResponseDto dto = new CartInfoResponseDto();
        dto.setQuantity(cart.getQuantity());
        dto.setProduct(cart.getProduct());
        return dto;
    }

    @PreAuthorize("hasRole('USER')")
    @DeleteMapping
    public ResponseEntity<?> deleteProductFormCart(@RequestParam Integer cartId){
        cartService.removeFromCart(cartId);
        return ResponseEntity.ok().body("Remove item from cart successfully");
    }
}
