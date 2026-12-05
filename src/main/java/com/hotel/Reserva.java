package com.hotel;

import java.time.LocalDate;

public record Reserva(
        String habitacion, String cliente, LocalDate fecha )
{

}
