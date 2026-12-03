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

}
