package com.cancha.canchas.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Reservas {
    // Identificador único de la reserva (Idreserva)
    private Long idReserva;
    
    // Referencia al ID del microservicio de Canchas [cite: 17]
    private Long canchaId;
    
    // Nombre del cliente que realiza la reserva 
    private String nombre;
    
    // Fecha de la reserva (Formato: YYYY-MM-DD) 
    private LocalDate fecha;
    
    // Horarios de la reserva 
    private LocalTime horaInicio;
    private LocalTime horaFin;

    // --- Constructores ---
    public Reservas() {}

    public Reservas(Long idReserva, Long canchaId, String nombre, LocalDate fecha, LocalTime horaInicio, LocalTime horaFin) {
        this.idReserva = idReserva;
        this.canchaId = canchaId;
        this.nombre = nombre;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }

    // --- Getters y Setters ---
    public Long getIdReserva() { return idReserva; }
    public void setIdReserva(Long idReserva) { this.idReserva = idReserva; }

    public Long getCanchaId() { return canchaId; }
    public void setCanchaId(Long canchaId) { this.canchaId = canchaId; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public LocalTime getHoraInicio() { return horaInicio; }
    public void setHoraInicio(LocalTime horaInicio) { this.horaInicio = horaInicio; }

    public LocalTime getHoraFin() { return horaFin; }
    public void setHoraFin(LocalTime horaFin) { this.horaFin = horaFin; }
}
