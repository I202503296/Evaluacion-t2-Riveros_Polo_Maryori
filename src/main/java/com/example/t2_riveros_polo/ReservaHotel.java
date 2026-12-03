package com.example.t2_riveros_polo;

import java.time.LocalDate;

public class ReservaHotel {
    public String registrarHabitacion(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        if (numeroHabitacion == null || numeroHabitacion.trim().isEmpty() ||
                nombreCliente == null || nombreCliente.trim().isEmpty() ||
                fechaReserva == null) {
            return "Debe ingresar los datos requeridos";
        }
        if (!numeroHabitacion.matches("^[1-3][0-9]{2}$")) {
            return "Ingrese una habitación valida";
        }
        String soloLetras = nombreCliente.replaceAll("[^a-zA-ZáéíóúÁÉÍÓÚñÑ]", "");
        if (soloLetras.length() < 4) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }
        if (!fechaReserva.isAfter(LocalDate.now())) {
            return "Debe ingresar una fecha valida";
        }

        return "El registro ha sido exitoso";

    }

}
