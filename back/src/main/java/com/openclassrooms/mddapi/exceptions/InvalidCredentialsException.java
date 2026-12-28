package com.openclassrooms.mddapi.exceptions;

public class InvalidCredentialsException extends RuntimeException {
    public InvalidCredentialsException() {
        super("Adresse e-mail ou mot de passe incorrect.");
    }
}
