package com.hotel;

import java.time.LocalDate;

public class ReservaService {

    private final ReservaRepository repository;

    public ReservaService(ReservaRepository repository) {
        this.repository = repository;
    }

    public String registrar(String habitacion, String cliente, LocalDate fecha) {
        return null; // aún sin implementar
    }


}