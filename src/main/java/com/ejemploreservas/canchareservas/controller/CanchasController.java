package com.ejemploreservas.canchareservas.controller;

import org.springframework.web.bind.annotation.*;

import com.ejemploreservas.canchareservas.model.Cancha;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/canchas")
public class CanchasController {
    
    private List<Cancha> listaCanchas = new ArrayList<>();

    @GetMapping
    public List<Cancha> listarTodas() {
        return listaCanchas;
    }

    @PostMapping
    public Cancha registrarCancha(@RequestBody Cancha cancha) {
        listaCanchas.add(cancha);
        return cancha;
    }
}