package com.codigo.cowork.controller;

import com.codigo.cowork.dto.ReservaRequestDTO;
import com.codigo.cowork.dto.ReservaResponseDTO;
import com.codigo.cowork.service.ReservaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reservas")
public class ReservaController {

    private final ReservaService service;

    public ReservaController(ReservaService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<ReservaResponseDTO> crear(@RequestBody ReservaRequestDTO dto) {
        return new ResponseEntity<>(service.crear(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ReservaResponseDTO obtenerPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @GetMapping
    public List<ReservaResponseDTO> buscar(
            @RequestParam(required = false) String estado,
            @RequestParam(required = false) LocalDate fecha,
            @RequestParam(required = false) Long salaId) {
        return service.buscarTodas(estado, fecha, salaId);
    }

    @GetMapping("/sala/{salaId}")
    public List<ReservaResponseDTO> listarPorSala(@PathVariable Long salaId) {
        return service.buscarPorSala(salaId);
    }

    @PutMapping("/{id}/estado")
    public ReservaResponseDTO cambiarEstado(
            @PathVariable Long id,
            @RequestParam("nuevoEstado") String nuevoEstado) {
        return service.actualizarEstado(id, nuevoEstado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    // Endpoint para MultipartFile
    @PostMapping("/{id}/comprobante")
    public Map<String, Object> subirComprobante(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file,
            @RequestHeader("X-Cliente-Id") String clienteId) {

        return Map.of(
                "archivo", file.getOriginalFilename(),
                "tamaño_bytes", file.getSize(),
                "cliente_id", clienteId,
                "mensaje", "Archivo recibido para la reserva " + id
        );
    }
}