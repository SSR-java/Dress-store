package org.example.dressstore.validator;

import org.example.dressstore.constants.ErrorCode;
import org.example.dressstore.controller.dto.*;
import org.example.dressstore.domains.Cart;
import org.example.dressstore.domains.Payments;
import org.example.dressstore.domains.Products;
import org.example.dressstore.domains.Users;
import org.example.dressstore.exception.BusinessException;
import org.springframework.http.HttpStatus;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDateTime;


public class RequestValidator {

    public Users getValidRegisterRequest(RegisterRequestDto dto) throws BusinessException {

        // Validation
        if (dto.getName() == null || dto.getName().trim().isEmpty()) {
            throw new BusinessException("Name is required", ErrorCode.UNPROCESSED_ENTITY, HttpStatus.UNPROCESSABLE_ENTITY);
        }

        if (dto.getEmail() == null || !dto.getEmail().matches("^[a-zA-Z0-9_@.]+$")) {
            throw new BusinessException("Invalid email format", ErrorCode.UNPROCESSED_ENTITY, HttpStatus.UNPROCESSABLE_ENTITY);
        }

        if (dto.getPassword() == null || dto.getPassword().length() > 50) {
            throw new BusinessException("Password must be 50 characters or less", ErrorCode.UNPROCESSED_ENTITY,HttpStatus.UNPROCESSABLE_ENTITY);
        }

        if (dto.getPhone() == null || dto.getPhone().length() > 10) {
            throw new BusinessException("Phone number must be 10 digits or less", ErrorCode.UNPROCESSED_ENTITY, HttpStatus.UNPROCESSABLE_ENTITY);
        }

        if (dto.getAddress() == null || dto.getAddress().length() > 50) {
            throw new BusinessException("Address must be 50 characters or less", ErrorCode.UNPROCESSED_ENTITY, HttpStatus.UNPROCESSABLE_ENTITY);
        }


        // Mapping
        Users user = new Users();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setPhone(dto.getPhone());
        user.setAddress(dto.getAddress());

        return user;

    }

    public Cart getValidCartRequest(AddToCartRequestDto dto){

        if(dto.getUserId() == null || !dto.getUserId().toString().matches("^\\d+(\\.\\d{1,2})?$")){
            throw  new BusinessException("Invalid user Id",ErrorCode.UNPROCESSED_ENTITY,HttpStatus.UNPROCESSABLE_ENTITY);
        }
        if(dto.getProductId() == null || !dto.getProductId().toString().matches("^\\d+(\\.\\d{1,2})?$")){
            throw  new BusinessException("Invalid product Id",ErrorCode.UNPROCESSED_ENTITY,HttpStatus.UNPROCESSABLE_ENTITY);
        }
        if(dto.getQuantity() == null || !dto.getQuantity().toString().matches("^\\d+(\\.\\d{1,2})?$")){
            throw  new BusinessException("Invalid amount",ErrorCode.UNPROCESSED_ENTITY,HttpStatus.UNPROCESSABLE_ENTITY);
        }

        Cart cart = new Cart();
//        cart.setUserId(dto.getUserId());
//        cart.setProductId(dto.getProductId());
        cart.setQuantity(dto.getQuantity());

        return cart;
    }

    public Products getValidUpdateProductRequest(UpdateProductRequestDto dto, Integer id) {

        dto.setProductId(BigInteger.valueOf(id));

        if (dto.getProductId() == null) {
            throw new BusinessException(
                    "Product ID is required for update",
                    ErrorCode.INVALID_PRODUCT,
                    HttpStatus.BAD_REQUEST
            );
        }

        if (dto.getProductName() != null && dto.getProductName().trim().isEmpty()) {
            throw new BusinessException("Product name cannot be empty", ErrorCode.INVALID_PRODUCT, HttpStatus.BAD_REQUEST);
        }

        if (dto.getCategory() != null && dto.getCategory().trim().isEmpty()) {
            throw new BusinessException("Category cannot be empty", ErrorCode.INVALID_PRODUCT, HttpStatus.BAD_REQUEST);
        }

        if (dto.getBrand() != null && dto.getBrand().trim().isEmpty()) {
            throw new BusinessException("Brand cannot be empty", ErrorCode.INVALID_PRODUCT, HttpStatus.BAD_REQUEST);
        }

        if (dto.getPrice() != null && dto.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("Price must be greater than 0", ErrorCode.INVALID_PRODUCT, HttpStatus.BAD_REQUEST);
        }

        if (dto.getSize() != null && dto.getSize().trim().isEmpty()) {
            throw new BusinessException("Size cannot be empty", ErrorCode.INVALID_PRODUCT, HttpStatus.BAD_REQUEST);
        }

        if (dto.getColor() != null && dto.getColor().trim().isEmpty()) {
            throw new BusinessException("Color cannot be empty", ErrorCode.INVALID_PRODUCT, HttpStatus.BAD_REQUEST);
        }

        if (dto.getStock() != null && dto.getStock() < 0) {
            throw new BusinessException("Stock cannot be negative", ErrorCode.INVALID_PRODUCT, HttpStatus.BAD_REQUEST);
        }

        if (dto.getProductDescription() != null && dto.getProductDescription().trim().isEmpty()) {
            throw new BusinessException("Description cannot be empty", ErrorCode.INVALID_PRODUCT, HttpStatus.BAD_REQUEST);
        }

        if (dto.getCreatedDate() != null && dto.getCreatedDate().isAfter(LocalDateTime.now())) {
            throw new BusinessException("Created date cannot be in the future", ErrorCode.INVALID_PRODUCT, HttpStatus.BAD_REQUEST);
        }

        Products product = new Products();
        product.setProductId(dto.getProductId());
        product.setProductName(dto.getProductName());
        product.setCategory(dto.getCategory());
        product.setBrand(dto.getBrand());
        product.setPrice(dto.getPrice());
        product.setProductSize(dto.getSize());
        product.setColor(dto.getColor());
        product.setStock(dto.getStock());
        product.setProductDescription(dto.getProductDescription());
        product.setCreatedDate(LocalDateTime.now());

        return product;
    }

    public Products getValidAddProductRequest(AddProductRequestDto dto){

        if (dto.getProductName() != null && dto.getProductName().trim().isEmpty()) {
            throw new BusinessException("Product name cannot be empty", ErrorCode.INVALID_PRODUCT, HttpStatus.BAD_REQUEST);
        }

        if (dto.getCategory() != null && dto.getCategory().trim().isEmpty()) {
            throw new BusinessException("Category cannot be empty", ErrorCode.INVALID_PRODUCT, HttpStatus.BAD_REQUEST);
        }

        if (dto.getBrand() != null && dto.getBrand().trim().isEmpty()) {
            throw new BusinessException("Brand cannot be empty", ErrorCode.INVALID_PRODUCT, HttpStatus.BAD_REQUEST);
        }

        if (dto.getPrice() != null &&  dto.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("Price must be greater than 0", ErrorCode.INVALID_PRODUCT, HttpStatus.BAD_REQUEST);
        }

        if (dto.getSize() != null && dto.getSize().trim().isEmpty()) {
            throw new BusinessException("Size cannot be empty", ErrorCode.INVALID_PRODUCT, HttpStatus.BAD_REQUEST);
        }

        if (dto.getColor() != null && dto.getColor().trim().isEmpty()) {
            throw new BusinessException("Color cannot be empty", ErrorCode.INVALID_PRODUCT, HttpStatus.BAD_REQUEST);
        }

        if (dto.getStock() != null && dto.getStock() < 0) {
            throw new BusinessException("Stock cannot be negative", ErrorCode.INVALID_PRODUCT, HttpStatus.BAD_REQUEST);
        }

        if (dto.getProductDescription() != null && dto.getProductDescription().trim().isEmpty()) {
            throw new BusinessException("Description cannot be empty", ErrorCode.INVALID_PRODUCT, HttpStatus.BAD_REQUEST);
        }

        if (dto.getCreatedDate() != null && dto.getCreatedDate().isAfter(LocalDateTime.now())) {
            throw new BusinessException("Created date cannot be in the future", ErrorCode.INVALID_PRODUCT, HttpStatus.BAD_REQUEST);
        }

        Products product = new Products();
        product.setProductName(dto.getProductName());
        product.setCategory(dto.getCategory());
        product.setBrand(dto.getBrand());
        product.setPrice(dto.getPrice());
        product.setProductSize(dto.getSize());
        product.setColor(dto.getColor());
        product.setStock(dto.getStock());
        product.setProductDescription(dto.getProductDescription());
        product.setCreatedDate(LocalDateTime.now());

        return product;
    }

    public Payments getValidPaymentRequest(PaymentRequestDto dto) throws BusinessException{
        //validation
        if(dto.getOrderId() == null ){
            throw new BusinessException("Order id is required",ErrorCode.INVALID_ORDER_ACCESS,HttpStatus.FORBIDDEN);
        }

        if (dto.getAmount() == null || !dto.getAmount().toString().matches("^\\d+(\\.\\d{1,2})?$")) {
            throw new BusinessException("Invalid amount format", ErrorCode.UNPROCESSED_ENTITY, HttpStatus.UNPROCESSABLE_ENTITY);
        }
        if (dto.getMethod() == null || !dto.getMethod().matches("^(CARD|UPI)$")) {
            throw new BusinessException("Invalid payment method not allowed", ErrorCode.PAYMENT_MISMATCH, HttpStatus.BAD_REQUEST);
        }

        //mapping
        Payments payments = new Payments();
//        payments.setOrderId(dto.getOrderId());
        payments.setAmount(dto.getAmount());
        payments.setMethod("CARD");
        return payments;
    }

}
