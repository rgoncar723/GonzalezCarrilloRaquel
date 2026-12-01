package com.example.gonzalezcarrilloraquelejercicio3.exception;

public class RoomNotFoundException extends RuntimeException {
    public RoomNotFoundException(Long id) {
        super(String.format("No existe ninguna habitación con id %d\n",id));
    }
}
