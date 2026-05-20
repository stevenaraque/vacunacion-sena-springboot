package co.sena.cimm.adso.vacunacion.repository;

import co.sena.cimm.adso.vacunacion.model.Vacuna;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface VacunaRepository extends JpaRepository<Vacuna, Long> {

    // Método 1: Buscar por lote y nombre
    Optional<Vacuna> findByLoteAndNombre(String lote, String nombre);

    // Método 2: Vacunas que no han vencido (fecha_vencimiento > fecha dada)
    List<Vacuna> findByFechaVencimientoAfter(LocalDate fecha);

    // Método 3: Buscar por laboratorio
    List<Vacuna> findByLaboratorio(String laboratorio);
}