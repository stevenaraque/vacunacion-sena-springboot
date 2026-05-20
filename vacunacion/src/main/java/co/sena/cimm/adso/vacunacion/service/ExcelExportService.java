package co.sena.cimm.adso.vacunacion.service;

import co.sena.cimm.adso.vacunacion.model.RegistroVacunacion;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

@Service
public class ExcelExportService {

    public byte[] generarExcelRegistros(List<RegistroVacunacion> registros) throws IOException {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Registros de Vacunacion");

        Row header = sheet.createRow(0);
        String[] titulos = {"ID", "Paciente", "Documento", "Vacuna", "Lote", "Laboratorio", 
                           "Fecha Vacunacion", "Personal Medico", "Lugar", "Observaciones"};
        
        for (int i = 0; i < titulos.length; i++) {
            Cell cell = header.createCell(i);
            cell.setCellValue(titulos[i]);
            Font font = workbook.createFont();
            font.setBold(true);
            CellStyle style = workbook.createCellStyle();
            style.setFont(font);
            cell.setCellStyle(style);
        }

        int rowNum = 1;
        for (RegistroVacunacion r : registros) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(r.getId());
            row.createCell(1).setCellValue(r.getPaciente().getNombreCompleto());
            row.createCell(2).setCellValue(r.getPaciente().getDocumento());
            row.createCell(3).setCellValue(r.getVacuna().getNombre());
            row.createCell(4).setCellValue(r.getVacuna().getLote());
            row.createCell(5).setCellValue(r.getVacuna().getLaboratorio());
            row.createCell(6).setCellValue(r.getFechaVacunacion().toString());
            row.createCell(7).setCellValue(r.getPersonalMedico().getNombreCompleto());
            row.createCell(8).setCellValue(r.getLugarVacunacion());
            row.createCell(9).setCellValue(r.getObservaciones() != null ? r.getObservaciones() : "");
        }

        for (int i = 0; i < titulos.length; i++) {
            sheet.autoSizeColumn(i);
        }

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        workbook.write(out);
        workbook.close();
        return out.toByteArray();
    }
}