package com.example.banking.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class AlwaysThrowException {

    private static final Logger LOGGER = LoggerFactory.getLogger(AlwaysThrowException.class);

    public void throwException(float chance) {
        if (Math.random() < chance) {
            RuntimeException ex = new RuntimeException("sample exception");
            LOGGER.error("Random exception triggered in AlwaysThrowException with chance {}", chance, ex);
            throw ex;
        }
    }
}
