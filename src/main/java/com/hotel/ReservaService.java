package com.hotel;

import java.time.LocalDate;

public class ReservaService {

    static final String MSG_EXITO = "El registro ha sido exitoso";
    static final String MSG_VACIO = "Debe ingresar los datos requeridos";
    static final String MSG_HABITACION = "Ingrese una habitación valida";
    static final String MSG_NOMBRE = "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
    static final String MSG_FECHA = "Debe ingresar una fecha valida";

    private final ReservaRepository repository;

    public ReservaService(ReservaRepository repository) {
        this.repository = repository;
    }

    public String registrar(String habitacion, String cliente, LocalDate fecha) {
        if (hayCamposVacios(habitacion, cliente, fecha)) return MSG_VACIO;
        if (!esHabitacionValida(habitacion)) return MSG_HABITACION;
        if (!esNombreValido(cliente)) return MSG_NOMBRE;
        if (!esFechaValida(fecha)) return MSG_FECHA;

        repository.guardar(new Reserva(habitacion, cliente, fecha));
        return MSG_EXITO;
    }

    private boolean hayCamposVacios(String habitacion, String cliente, LocalDate fecha) {
        return habitacion == null || habitacion.isBlank()
                || cliente == null || cliente.isBlank()
                || fecha == null;
    }

    private boolean esHabitacionValida(String habitacion) {
        return habitacion.matches("[123][0-9]{2}");
    }

    private boolean esNombreValido(String cliente) {
        return cliente.chars().filter(Character::isLetter).count() >= 4;
    }

    private boolean esFechaValida(LocalDate fecha) {
        return fecha.isAfter(LocalDate.now());
    }
}