package co.sena.cimm.adso.vacunacion.repository;

import co.sena.cimm.adso.vacunacion.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Long> {

    // Método 1: Buscar por documento
    // Spring genera: SELECT * FROM pacientes WHERE documento = ?
    Optional<Paciente> findByDocumento(String documento);

    // Método 2: Buscar por nombre o apellido (contiene, ignorando mayúsculas)
    // Spring genera: SELECT * FROM pacientes WHERE UPPER(nombres) LIKE UPPER('%texto%') OR UPPER(apellidos) LIKE UPPER('%texto%')
    List<Paciente> findByNombresContainingIgnoreCaseOrApellidosContainingIgnoreCase(
            String nombres, String apellidos);

    // Método 3: SQL personalizado con @Query
    @Query("SELECT p FROM Paciente p WHERE p.documento = :doc")
    Optional<Paciente> buscarPorDocumento(@Param("doc") String doc);
}