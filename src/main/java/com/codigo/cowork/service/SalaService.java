package com.codigo.cowork.service;

import com.codigo.cowork.dto.SalaRequestDTO;
import com.codigo.cowork.dto.SalaResponseDTO;
import com.codigo.cowork.mapper.SalaMapper;
import com.codigo.cowork.model.Sala;
import com.codigo.cowork.repository.SalaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SalaService {

    private final SalaRepository salaRepository;
    private final ReservaService reservaService;

    // Inyectamos ReservaService para poder borrar en cascada
    public SalaService(SalaRepository salaRepository, ReservaService reservaService) {
        this.salaRepository = salaRepository;
        this.reservaService = reservaService;
    }

    public SalaResponseDTO crear(SalaRequestDTO dto) {
        Sala sala = SalaMapper.toEntity(dto);
        // Regla R6 - Inicializar activa en true si no se envía
        if (sala.getActiva() == null) {
            sala.setActiva(true);
        }
        Sala guardada = salaRepository.save(sala);
        return SalaMapper.toDTO(guardada);
    }

    public List<SalaResponseDTO> listarTodas() {
        return salaRepository.findAll().stream()
                .map(SalaMapper::toDTO)
                .collect(Collectors.toList());
    }

    public SalaResponseDTO buscarPorId(Long id) {
        return salaRepository.findById(id)
                .map(SalaMapper::toDTO)
                .orElseThrow(() -> new RuntimeException("Sala no encontrada"));
    }

    public SalaResponseDTO actualizar(Long id, SalaRequestDTO dto) {
        Sala salaExistente = salaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sala no encontrada"));

        salaExistente.setCodigo(dto.codigo());
        salaExistente.setNombre(dto.nombre());
        salaExistente.setCapacidad(dto.capacidad());
        salaExistente.setUbicacion(dto.ubicacion());
        if(dto.activa() != null) salaExistente.setActiva(dto.activa());

        return SalaMapper.toDTO(salaRepository.save(salaExistente));
    }

    public void eliminar(Long id) {
        // Regla R6 - Borrado en cascada
        reservaService.eliminarPorSalaId(id);
        salaRepository.deleteById(id);
    }
}
