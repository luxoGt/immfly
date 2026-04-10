package com.challenge.immfly.infrastructure.exception;

import com.challenge.immfly.domain.exception.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.web.servlet.error.DefaultErrorAttributes;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.io.IOException;

@ControllerAdvice
public class RestErrorHandler {

    private static final Logger LOGGER = LoggerFactory.getLogger(RestErrorHandler.class);
    private static final String ERROR_ATTRIBUTE = DefaultErrorAttributes.class.getName() + ".ERROR";


    @ExceptionHandler(NoProductOrderException.class)
    public void handleNoProductOrderException(NoProductOrderException e,
                                                 HttpServletRequest request,
                                                 HttpServletResponse response) throws IOException {


        redirectTo(e, HttpStatus.BAD_REQUEST, request, response);
    }

    @ExceptionHandler(OrderAlreadyExistException.class)
    public void handleOrderAlreadyExistException(OrderAlreadyExistException e,
                                                        HttpServletRequest request,
                                                        HttpServletResponse response) throws IOException {


        redirectTo(e, HttpStatus.BAD_REQUEST, request, response);
    }


    @ExceptionHandler(InsufficientProductStockException.class)
    public void handleInsufficientProductStockException(InsufficientProductStockException e,
                                                   HttpServletRequest request,
                                                   HttpServletResponse response) throws IOException {
        redirectTo(e, HttpStatus.BAD_REQUEST, request, response);
    }


    @ExceptionHandler(BuyerDetailsInvalidException.class)
    public void handleBuyerDetailsInvalidException(BuyerDetailsInvalidException e,
                                               HttpServletRequest request,
                                               HttpServletResponse response) throws IOException {
        redirectTo(e, HttpStatus.UNPROCESSABLE_ENTITY, request, response);
    }


    @ExceptionHandler(ProductNotFoundException.class)
    public void handleProductNotFoundException(ProductNotFoundException e,
                                               HttpServletRequest request,
                                               HttpServletResponse response) throws IOException {
        redirectTo(e, HttpStatus.BAD_REQUEST, request, response);
    }

    @ExceptionHandler(OrderNotFoundException.class)
    public void handleOrderNotFoundException(OrderNotFoundException e,
                                             HttpServletRequest request,
                                             HttpServletResponse response) throws IOException {
        redirectTo(e, HttpStatus.BAD_REQUEST, request, response);
    }


    private void redirectTo(RuntimeException e,
                            HttpStatus httpStatus,
                            HttpServletRequest request,
                            HttpServletResponse response) throws IOException {
        LOGGER.error(e.getMessage());
        request.setAttribute(ERROR_ATTRIBUTE, e);
        response.sendError(httpStatus.value());
    }


}
