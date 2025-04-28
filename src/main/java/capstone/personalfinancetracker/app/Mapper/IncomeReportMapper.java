package capstone.personalfinancetracker.app.Mapper;

import capstone.personalfinancetracker.app.DTO.IncomeReportDTO;
import capstone.personalfinancetracker.app.Entities.IncomeReport;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

/**
 * IncomeReportMapper is a Mapper Class that is responsible for converting between
 * an Entity and its corresponding DTO and vice versa.
 */
@Service
public class IncomeReportMapper {

    /**
     * This method converts from a IncomeReport entity to a IncomeReportDTO
     * @param incomeReport - the IncomeReport being converted
     * @return - IncomeReportDTO
     */
    public IncomeReportDTO convertToIncomeReportDTO(IncomeReport incomeReport) {

        // creates a IncomeReportDTO that will be returned
        IncomeReportDTO incomeReportDTO = new IncomeReportDTO();

        // Creates a SimpleDateFormat object to help format date and last saved and two Strings are created to store the formatted dates
        SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
        String formattedReportDate = formatter.format(incomeReport.getIncomeReportCreationDate());
        String formattedReportLastSavedDate = formatter.format(incomeReport.getIncomeReportLastSavedDate());

        // sets incomeReportDTO fields using the field data from the incomeReport entity
        incomeReportDTO.setIncomeReportId(incomeReport.getIncomeReportId());
        incomeReportDTO.setIncomeReportName(incomeReport.getIncomeReportName());
        incomeReportDTO.setIncomeReportDate(formattedReportDate);
        incomeReportDTO.setIncomeReportLastSaved(formattedReportLastSavedDate);
        incomeReportDTO.setIncomeReportDescription(incomeReport.getIncomeReportDescription());

        // returns the new incomeReportDTO
        return incomeReportDTO;
    }

    /**
     * This method converts an ArrayList of IncomeReports to an ArrayList of IncomeReportDTOs
     * @param incomeReports - the ArrayList of IncomeReport's being converted
     * @return - IncomeReportDTO ArrayList
     */
    public ArrayList<IncomeReportDTO> convertToIncomeReportDTOs(ArrayList<IncomeReport> incomeReports) {

        // creates an ArrayList of IncomeReportDTOs that will be returned from the method
        ArrayList<IncomeReportDTO> incomeReportDTOs = new ArrayList<>();

        // creates a SimpleDateFormat object that will help format date fields
        SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");

        // For each loop that iterates through each IncomeReport passed into the method
        for (IncomeReport incomeReport : incomeReports) {

            // Creates a IncomeReportDTO that will be added to the ArrayList of IncomeReportDTO's
            IncomeReportDTO incomeReportDTO = new IncomeReportDTO();

            // Creates two strings that will store the formatted ReportData and ReportLastSavedDate fields
            String formattedReportDate = formatter.format(incomeReport.getIncomeReportCreationDate());
            String formattedReportLastSavedDate = formatter.format(incomeReport.getIncomeReportLastSavedDate());

            // sets the current incomeReportDTO fields using the field data from the current incomeReport Entity
            incomeReportDTO.setIncomeReportId(incomeReport.getIncomeReportId());
            incomeReportDTO.setIncomeReportName(incomeReport.getIncomeReportName());
            incomeReportDTO.setIncomeReportDate(formattedReportDate);
            incomeReportDTO.setIncomeReportLastSaved(formattedReportLastSavedDate);
            incomeReportDTO.setIncomeReportDescription(incomeReport.getIncomeReportDescription());

            // adds the current incomeReportDTO to the incomeReportDTO's ArrayList
            incomeReportDTOs.add(incomeReportDTO);
        }

        // adds the current incomeReportDTO to the incomeReportDTO's ArrayList
        return incomeReportDTOs;
    }

    /**
     * This method converts a IncomeReportDTO to a IncomeReport entity
     * @param incomeReportDTO - the IncomeReportDTO being converted
     * @return - BudgetReport Entity
     * @throws ParseException
     */
    public IncomeReport convertToIncomeReport(IncomeReportDTO incomeReportDTO) throws ParseException {

        // creates a new IncomeReport Entity that will be returned from the method
        IncomeReport incomeReport = new IncomeReport();

        // Creates a new SimpleDateFormat object that will help format date fields
        SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");

        // Two date objects are created
        Date creationDate = formatter.parse(incomeReportDTO.getIncomeReportDate());
        Date lastSavedDate = formatter.parse(incomeReportDTO.getIncomeReportLastSaved());

        // sets incomeReport field values
        incomeReport.setIncomeReportName(incomeReportDTO.getIncomeReportName());
        incomeReport.setIncomeReportCreationDate(new Timestamp(creationDate.getTime()));
        incomeReport.setIncomeReportLastSavedDate(new Timestamp(lastSavedDate.getTime()));
        incomeReport.setIncomeReportDescription(incomeReportDTO.getIncomeReportDescription());

        // returns the incomeReport entity
        return incomeReport;
    }

    /**
     * This method converts an ArrayList of IncomeReportDTO's to an ArrayList of IncomeReports
     * @param incomeReportDTOs - the ArrayList of incomeReportDTO's being converted
     * @return - An ArrayList of IncomeReports
     * @throws ParseException
     */
    public ArrayList<IncomeReport> convertToIncomeReports(ArrayList<IncomeReportDTO> incomeReportDTOs) throws ParseException {

        // creates an ArrayList to store IncomeReport entities
        ArrayList<IncomeReport> incomeReports = new ArrayList<>();

        // Creates a SimpleDateFormat object that helps format Dates
        SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");

        // For each loop iterates through the ArrayList of IncomeReportDTO's passed into the method
        for (IncomeReportDTO incomeReportDTO : incomeReportDTOs) {

            // creates a IncomeReport entity to be added to the IncomeReport ArrayList
            IncomeReport incomeReport = new IncomeReport();

            // creates two date objects to store dates
            Date creationDate = formatter.parse(incomeReportDTO.getIncomeReportDate());
            Date lastSavedDate = formatter.parse(incomeReportDTO.getIncomeReportLastSaved());

            // sets the current incomeReport field values
            incomeReport.setIncomeReportName(incomeReportDTO.getIncomeReportName());
            incomeReport.setIncomeReportCreationDate(new Timestamp(creationDate.getTime()));
            incomeReport.setIncomeReportLastSavedDate(new Timestamp(lastSavedDate.getTime()));
            incomeReport.setIncomeReportDescription(incomeReportDTO.getIncomeReportDescription());

            // adds the current incomeReport to the incomeReports ArrayList
            incomeReports.add(incomeReport);
        }

        // returns the ArrayList of IncomeReport Entities
        return incomeReports;
    }
}
