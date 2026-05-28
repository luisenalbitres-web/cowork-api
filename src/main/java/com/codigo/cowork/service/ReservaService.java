package com.codigo.cowork.service;

import com.codigo.cowork.dto.ReservaRequestDTO;
import com.codigo.cowork.dto.ReservaResponseDTO;
import com.codigo.cowork.mapper.ReservaMapper;
import com.codigo.cowork.model.Reserva;
import com.codigo.cowork.repository.ReservaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservaService {

    private final ReservaRepository repository;

    public ReservaService(ReservaRepository repository) {
        this.repository = repository;
    }

    public ReservaResponseDTO crear(ReservaRequestDTO dto) {
        Reserva reserva = ReservaMapper.toEntity(dto);
        reserva.setEstado("PENDIENTE"); // Regla R6 - Inicial siempre PENDIENTE
        Reserva guardada = repository.save(reserva);
        return ReservaMapper.toDTO(guardada);
    }

    public ReservaResponseDTO buscarPorId(Long id) {
        return repository.findById(id).map(ReservaMapper::toDTO)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));
    }

    public List<ReservaResponseDTO> buscarTodas(String estado, LocalDate fecha, Long salaId) {
        return repository.findAll().stream()
                // Combinación de filtros (Intersección) - R6
                .filter(r -> estado == null || r.getEstado().equalsIgnoreCase(estado))
                .filter(r -> fecha == null || r.getFecha().equals(fecha))
                .filter(r -> salaId == null || r.getSalaId().equals(salaId))
                .map(ReservaMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<ReservaResponseDTO> buscarPorSala(Long salaId) {
        return repository.findAll().stream()
                .filter(r -> r.getSalaId().equals(salaId))
                .map(ReservaMapper::toDTO)
                .collect(Collectors.toList());
    }

    public ReservaResponseDTO actualizarEstado(Long id, String nuevoEstado) {
        // Regla R6 - Validación de estado
        if (!nuevoEstado.equals("PENDIENTE") && !nuevoEstado.equals("CONFIRMADA") && !nuevoEstado.equals("CANCELADA")) {
            throw new RuntimeException("Estado inválido. Solo se permite: PENDIENTE, CONFIRMADA o CANCELADA");
        }

        Reserva reserva = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));

        reserva.setEstado(nuevoEstado);
        return ReservaMapper.toDTO(repository.save(reserva));
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    public void eliminarPorSalaId(Long salaId) {
        repository.deleteBySalaId(salaId); // Para el borrado en cascada
    }
}
