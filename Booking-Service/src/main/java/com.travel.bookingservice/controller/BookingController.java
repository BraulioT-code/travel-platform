package com.travel.bookingservice.controller;

// ¡ESTA LÍNEA FALTABA y es lo que causaba los errores de "cannot find symbol"!
import org.springframework.web.bind.annotation.*;

import com.travel.bookingservice.dto.*;
import java.math.BigDecimal; // Necesaria para el constructor de Money

@RestController
@RequestMapping("/api/booking/v1")
public class BookingController {

    @PostMapping("/reservations")
    public ReservationDto createReservation(@RequestBody CreateReservationRequest request) {
        // Lógica para procesar el pago, contactar proveedores y guardar en la BD.
        // Retorna una respuesta de confirmación.
        // ...
        return new ReservationDto("RES-9001001", "CONFIRMED", "H-77XYZ", new Money("USD", new BigDecimal("1890.50")));
    }

    @GetMapping("/reservations/{id}")
    public ReservationDto getReservationStatus(@PathVariable String id) {
        // Lógica para consultar el estado de la reserva en la BD.
        // ...
        return new ReservationDto(id, "CONFIRMED", "H-77XYZ", new Money("USD", new BigDecimal("1890.50")));
    }
}