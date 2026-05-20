package co.sena.cimm.adso.vacunacion.service;

import co.sena.cimm.adso.vacunacion.model.Paciente;
import co.sena.cimm.adso.vacunacion.repository.PacienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PacienteService {

    private final PacienteRepository pacienteRepository;

    // Inyección por constructor — la forma recomendada
    public PacienteService(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    // Listar todos ordenados por apellido
    @Transactional(readOnly = true)
    public List<Paciente> listarTodos() {
        return pacienteRepository.findAll()
                .stream()
                .sorted((a, b) -> a.getApellidos().compareTo(b.getApellidos()))
                .toList();
    }

    // Buscar por ID
    @Transactional(readOnly = true)
    public Paciente buscarPorId(Long id) {
        return pacienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paciente con ID " + id + " no encontrado"));
    }

    // Buscar por documento
    @Transactional(readOnly = true)
    public Paciente buscarPorDocumento(String documento) {
        return pacienteRepository.findByDocumento(documento)
                .orElseThrow(() -> new RuntimeException("Paciente con documento " + documento + " no encontrado"));
    }

    // Guardar o actualizar
    public Paciente guardar(Paciente paciente) {
        return pacienteRepository.save(paciente);
    }

    // Eliminar
    public void eliminar(Long id) {
        if (!pacienteRepository.existsById(id)) {
            throw new RuntimeException("Paciente no encontrado");
        }
        pacienteRepository.deleteById(id);
    }
    
}