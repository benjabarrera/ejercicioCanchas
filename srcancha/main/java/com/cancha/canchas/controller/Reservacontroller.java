package com.cancha.canchas.controller;

import com.cancha.canchas.model.Reservas;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/reservas")
public class Reservacontroller {

    // Lista en memoria para simular la persistencia de datos [cite: 22]
    private List<Reservas> listaReservas = new ArrayList<>();

    // 1. GET /reservas: Retorna todas las reservas [cite: 16, 26]
    @GetMapping
    public List<Reservas> listarTodas() {
        return listaReservas;
    }

    // 2. POST /reservas: Crea una nueva reserva [cite: 16, 26]
    @PostMapping
    public Reservas crearReserva(@RequestBody Reservas reserva) {
        listaReservas.add(reserva);
        return reserva;
    }

    // 3. GET /reservas/cancha/{canchaId}: Filtra reservas por ID de cancha [cite: 11, 26]
    @GetMapping("/cancha/{canchaId}")
    public List<Reservas> filtrarPorCancha(@PathVariable Long canchaId) {
        return listaReservas.stream()
                .filter(r -> r.getCanchaId().equals(canchaId))
                .collect(Collectors.toList());
    }
}
