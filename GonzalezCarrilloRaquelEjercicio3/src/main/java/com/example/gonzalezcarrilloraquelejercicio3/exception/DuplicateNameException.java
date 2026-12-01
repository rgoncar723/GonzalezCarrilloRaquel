package com.example.gonzalezcarrilloraquelejercicio3.exception;

public class DuplicateNameException extends RuntimeException {
    public DuplicateNameException(String name) {
        super(String.format("El nombre: %s ya esta registrado por una sala", name));
    }
}
