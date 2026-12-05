package com.hotel;

import java.time.LocalDate;

public class ReservaService {

    private final ReservaRepository repository;

    public ReservaService(ReservaRepository repository) {
        this.repository = repository;
    }

    public String registrar(String habitacion, String cliente, LocalDate fecha) {
        if (!habitacion.matches("[123][0-9]{2}")) {
            return "Ingrese una habitación valida";
        }
        if (cliente.chars().filter(Character::isLetter).count() < 4) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }
        if (!fecha.isAfter(LocalDate.now())) {
            return "Debe ingresar una fecha valida";
        }
        repository.guardar(new Reserva(habitacion, cliente, fecha));
        return "El registro ha sido exitoso";
    }

}