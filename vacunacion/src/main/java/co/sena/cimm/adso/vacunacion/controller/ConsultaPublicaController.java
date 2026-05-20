package co.sena.cimm.adso.vacunacion.controller;

import co.sena.cimm.adso.vacunacion.model.Paciente;
import co.sena.cimm.adso.vacunacion.model.RegistroVacunacion;
import co.sena.cimm.adso.vacunacion.service.PacienteService;
import co.sena.cimm.adso.vacunacion.service.RegistroVacunacionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/consulta")
public class ConsultaPublicaController {

    private final PacienteService pacienteService;
    private final RegistroVacunacionService registroService;

    public ConsultaPublicaController(PacienteService pacienteService,
                                      RegistroVacunacionService registroService) {
        this.pacienteService = pacienteService;
        this.registroService = registroService;
    }

    @GetMapping
    public String mostrarFormulario() {
        return "consulta/formulario";
    }

    @PostMapping
    public String buscar(@RequestParam String documento, Model model) {
        try {
            Paciente paciente = pacienteService.buscarPorDocumento(documento);
            List<RegistroVacunacion> registros = registroService.buscarPorDocumentoPaciente(documento);
            model.addAttribute("paciente", paciente);
            model.addAttribute("registros", registros);
            return "consulta/resultado";
        } catch (RuntimeException e) {
            model.addAttribute("error", "Paciente no encontrado con documento: " + documento);
            return "consulta/formulario";
        }
    }
}