package com.example.t2_riveros_polo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ReservaHotelTest {

    private ReservaHotel reservaHotel;

    @BeforeEach
    void setUp() {
        reservaHotel = new ReservaHotel();
    }

    @Test
    void test1_CamposEnBlanco() {
        String resultado = reservaHotel.registrarHabitacion("", "Carlos", LocalDate.now().plusDays(1));
        assertEquals("Debe ingresar los datos requeridos", resultado);
    }
    @Test
    void test2_HabitacionInvalida() {
        String resultado = reservaHotel.registrarHabitacion("405", "Carlos", LocalDate.now().plusDays(1));
        assertEquals("Ingrese una habitación valida", resultado);
    }
    @Test
    void test3_NombreClienteCorto() {
        String resultado = reservaHotel.registrarHabitacion("101", "Ana", LocalDate.now().plusDays(1));
        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", resultado);
    }
    @Test
    void test4_FechaReservaInvalida() {
        String resultado = reservaHotel.registrarHabitacion("205", "Carlos Perez", LocalDate.now());
        assertEquals("Debe ingresar una fecha valida", resultado);
    }
    @Test
    void test5_RegistroExitoso() {
        String resultado = reservaHotel.registrarHabitacion("301", "Maria Lopez", LocalDate.now().plusDays(2));
        assertEquals("El registro ha sido exitoso", resultado);
    }




}
