package com.hotel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class ReservaServiceTest {

    @Mock
    ReservaRepository repository;

    ReservaService service;

    @BeforeEach
    void setUp() {
        service = new ReservaService(repository);
    }

    @Test
    void test1_datosValidos_registroExitoso() {
        String r = service.registrar("101", "Carlos", LocalDate.now().plusDays(1));
        assertEquals("El registro ha sido exitoso", r);
        verify(repository).guardar(any(Reserva.class));
    }

    @Test
    void test2_habitacionInvalida_muestraError() {
        String r = service.registrar("401", "Carlos", LocalDate.now().plusDays(1));
        assertEquals("Ingrese una habitación valida", r);
        verify(repository, never()).guardar(any());
    }



}