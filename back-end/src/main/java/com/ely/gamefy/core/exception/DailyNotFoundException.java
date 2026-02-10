package com.ely.gamefy.core.exception;

public class DailyNotFoundException extends RuntimeException {
    public DailyNotFoundException(Long id) {
        super(
                "Daily não encontrada com o ID " + id
        );
    }
}
