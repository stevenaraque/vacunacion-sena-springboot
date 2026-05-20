package co.sena.cimm.adso.vacunacion.service;

import co.sena.cimm.adso.vacunacion.model.RegistroVacunacion;
import co.sena.cimm.adso.vacunacion.repository.RegistroVacunacionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class RegistroVacunacionService {

    private final RegistroVacunacionRepository registroRepository;

    public RegistroVacunacionService(RegistroVacunacionRepository registroRepository) {
        this.registroRepository = registroRepository;
    }

    @Transactional(readOnly = true)
    public List<RegistroVacunacion> listarTodos() {
        return registroRepository.findAll();
    }

    @Transactional(readOnly = true)
    public RegistroVacunacion buscarPorId(Long id) {
        return registroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Registro no encontrado"));
    }

    public RegistroVacunacion guardar(RegistroVacunacion registro) {
        return registroRepository.save(registro);
    }

    public void eliminar(Long id) {
        if (!registroRepository.existsById(id)) {
            throw new RuntimeException("Registro no encontrado");
        }
        registroRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<RegistroVacunacion> buscarPorDocumentoPaciente(String documento) {
        return registroRepository.findByPacienteDocumento(documento);
    }
}