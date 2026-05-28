package com.codigo.cowork.repository;

import com.codigo.cowork.model.Reserva;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ReservaRepository {

    private final List<Reserva> reservas = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong(1);

    public Reserva save(Reserva reserva) {
        if (reserva.getId() == null) {
            reserva.setId(counter.getAndIncrement());
            reservas.add(reserva);
        } else {
            // update logic
            for (int i = 0; i < reservas.size(); i++) {
                if (reservas.get(i).getId().equals(reserva.getId())) {
                    reservas.set(i, reserva);
                    break;
                }
            }
        }
        return reserva;
    }

    public List<Reserva> findAll() { return new ArrayList<>(reservas); }

    public Optional<Reserva> findById(Long id) {
        return reservas.stream().filter(r -> r.getId().equals(id)).findFirst();
    }

    public void deleteById(Long id) {
        reservas.removeIf(r -> r.getId().equals(id));
    }

    // Método para eliminar en cascada
    public void deleteBySalaId(Long salaId) {
        reservas.removeIf(r -> r.getSalaId().equals(salaId));
    }
}
