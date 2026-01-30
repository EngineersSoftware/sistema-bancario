package com.devsenior.andresh.domain.exceptions;

public class DatabaseTimeoutException extends RuntimeException {

    public DatabaseTimeoutException( String mensaje, Throwable causa ) {
        super( mensaje, causa );
    }

}
