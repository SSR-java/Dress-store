package org.example.dressstore.constants;

import lombok.Getter;

@Getter
public enum ErrorCode {

    INVALID_ROLE_ACCESS("ERR_403"),
    UNAUTHORIZED_ACCESS("ERR_401"),
    USER_NOT_FOUND("ERR_404"),
    PRODUCT_NOT_FOUND("ERR_404"),
    INVALID_PRODUCT_PRICE("ERR_400"),
    STOCK_NOT_AVAILABLE("ERR_400"),
    CART_EMPTY("ERR_400"),
    ORDER_NOT_FOUND("ERR_404"),
    INVALID_ORDER_ACCESS("ERR_403"),
    PAYMENT_MISMATCH("ERR_400"),
    DUPLICATE_PAYMENT("ERR_409"),
    ORDER_CANCELLATION_ERROR("ERR_400"),
    UNPROCESSED_ENTITY("ERR_422"),

    //What need's to be added.
    INVALID_PRODUCT("ERR_400");

    private final String code;

    ErrorCode(String code) {this.code = code;}
}
