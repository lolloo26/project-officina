package officina.database.service;

import jakarta.enterprise.context.ApplicationScoped;
import officina.database.web.rest.model.LavorazioneDTO;
import officina.database.web.rest.model.ProprietarioDTO;
import officina.database.web.rest.model.VeicoloDTO;
import officina.database.web.rest.model.VeicoloListResponse;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@ApplicationScoped
public class VeicoloExcelExporter {
    private static final String DATE_TIME_FORMAT = "yyyy-mm-dd hh:mm:ss";
    private static final String[] HEADERS = {
            "Targa", "Marca", "Modello", "Proprietario", "Cognome proprietario", "Telefono", "Email",
            "Ultimo ingresso", "Stato", "Descrizione lavorazione", "Data ingresso lavorazione",
            "Data inizio lavorazione", "Data fine lavorazione", "Data ritiro"
    };

    public byte[] esporta(VeicoloListResponse response) throws IOException {
        try (XSSFWorkbook workbook = new XSSFWorkbook(); ByteArrayOutputStream output = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet("Veicoli");
            CellStyle headerStyle = workbook.createCellStyle();
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerStyle.setFont(headerFont);

            CellStyle dateTimeStyle = workbook.createCellStyle();
            dateTimeStyle.setDataFormat(workbook.createDataFormat().getFormat(DATE_TIME_FORMAT));

            Row header = sheet.createRow(0);
            for (int column = 0; column < HEADERS.length; column++) {
                Cell cell = header.createCell(column);
                cell.setCellValue(HEADERS[column]);
                cell.setCellStyle(headerStyle);
            }

            List<VeicoloDTO> veicoli = response == null || response.getVeicoli() == null
                    ? List.of()
                    : response.getVeicoli();
            int rowIndex = 1;
            for (VeicoloDTO veicolo : veicoli) {
                ProprietarioDTO proprietario = veicolo.getProprietario();
                List<LavorazioneDTO> lavorazioni = veicolo.getLavorazioni() == null || veicolo.getLavorazioni().isEmpty()
                        ? Collections.singletonList(null)
                        : veicolo.getLavorazioni();

                for (LavorazioneDTO lavorazione : lavorazioni) {
                    Row row = sheet.createRow(rowIndex++);
                    setText(row, 0, veicolo.getTarga());
                    setText(row, 1, veicolo.getMarca());
                    setText(row, 2, veicolo.getModello());
                    setText(row, 3, proprietario == null ? null : proprietario.getNome());
                    setText(row, 4, proprietario == null ? null : proprietario.getCognome());
                    setText(row, 5, proprietario == null ? null : proprietario.getTelefono());
                    setText(row, 6, proprietario == null ? null : proprietario.getEmail());
                    setDateTime(row, 7, veicolo.getDataIngresso(), dateTimeStyle);
                    setText(row, 8, lavorazione == null ? null : lavorazione.getStato());
                    setText(row, 9, lavorazione == null ? null : lavorazione.getDescrizione());
                    setDateTime(row, 10, lavorazione == null ? null : lavorazione.getDataIngresso(), dateTimeStyle);
                    setDateTime(row, 11, lavorazione == null ? null : lavorazione.getDataInizioLavorazione(), dateTimeStyle);
                    setDateTime(row, 12, lavorazione == null ? null : lavorazione.getDataFineLavorazione(), dateTimeStyle);
                    setDateTime(row, 13, lavorazione == null ? null : lavorazione.getDataRitiro(), dateTimeStyle);
                }
            }

            for (int column = 0; column < HEADERS.length; column++) {
                sheet.autoSizeColumn(column);
            }

            workbook.write(output);
            return output.toByteArray();
        }
    }

    private void setText(Row row, int column, String value) {
        if (value != null) {
            row.createCell(column).setCellValue(value);
        }
    }

    private void setDateTime(Row row, int column, LocalDateTime value, CellStyle style) {
        if (value != null) {
            Cell cell = row.createCell(column);
            cell.setCellValue(value);
            cell.setCellStyle(style);
        }
    }
}

