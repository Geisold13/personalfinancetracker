package capstone.personalfinancetracker.app.Mapper;

import capstone.personalfinancetracker.app.DTO.BudgetReportDTO;
import capstone.personalfinancetracker.app.Entities.BudgetReport;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

/**
 * BudgetReportMapper is a Mapper Class that is responsible for converting between
 * an Entity and its corresponding DTO and vice versa.
 */
@Service
public class BudgetReportMapper {

    /**
     * This method converts from a BudgetReport entity to a BudgetReportDTO
     * @param budgetReport - the BudgetReport being converted
     * @return - BudgetReportDTO
     */
    public BudgetReportDTO convertToBudgetReportDTO(BudgetReport budgetReport) {

        // creates a BudgetReportDTO that will be returned
        BudgetReportDTO budgetReportDTO = new BudgetReportDTO();

        // Creates a SimpleDateFormat object to help format report date and last saved and two Strings are created to store the formatted dates
        SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
        String formattedReportDate = formatter.format(budgetReport.getBudgetReportCreationDate());
        String formattedReportLastSavedDate = formatter.format(budgetReport.getBudgetReportLastSavedDate());

        // sets budgetReportDTO fields using the field data from the budgetReport entity
        budgetReportDTO.setBudgetReportId(budgetReport.getBudgetReportId());
        budgetReportDTO.setBudgetReportName(budgetReport.getBudgetReportName());
        budgetReportDTO.setBudgetReportDate(formattedReportDate);
        budgetReportDTO.setBudgetReportLastSaved(formattedReportLastSavedDate);
        budgetReportDTO.setBudgetReportDescription(budgetReport.getBudgetReportDescription());

        // returns the new budgetReportDTO
        return budgetReportDTO;
    }

    /**
     * This method converts an ArrayList of BudgetReports to an ArrayList of BudgetReportDTOs
     * @param budgetReports - the ArrayList of BudgetReport's being converted
     * @return - BudgetReportDTO ArrayList
     */
    public ArrayList<BudgetReportDTO> convertToBudgetReportDTOs(ArrayList<BudgetReport> budgetReports) {

        // creates an ArrayList of BudgetReportDTOs that will be returned from the method
        ArrayList<BudgetReportDTO> budgetReportDTOs = new ArrayList<>();

        // creates a SimpleDateFormat object that will help format date fields
        SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");

        // For each loop that iterates through each BudgetReport passed into the method
        for (BudgetReport budgetReport : budgetReports) {

            // Creates a BudgetReportDTO that will be added to the ArrayList of BudgetReportDTO's
            BudgetReportDTO budgetReportDTO = new BudgetReportDTO();

            // Creates two strings that will store the formatted ReportDate and ReportLastSaveDate fields
            String formattedReportDate = formatter.format(budgetReport.getBudgetReportCreationDate());
            String formattedReportLastSavedDate = formatter.format(budgetReport.getBudgetReportLastSavedDate());

            // sets the current budgetReportDTO fields using the field data from the current budgetReport Entity
            budgetReportDTO.setBudgetReportId(budgetReport.getBudgetReportId());
            budgetReportDTO.setBudgetReportName(budgetReport.getBudgetReportName());
            budgetReportDTO.setBudgetReportDate(formattedReportDate);
            budgetReportDTO.setBudgetReportLastSaved(formattedReportLastSavedDate);
            budgetReportDTO.setBudgetReportDescription(budgetReport.getBudgetReportDescription());

            // adds the current budgetReportDTO to the budgetReportDTO's ArrayList
            budgetReportDTOs.add(budgetReportDTO);
        }

        // returns the budgetReportDTO's ArrayList
        return budgetReportDTOs;
    }

    /**
     * This method converts a BudgetReportDTO to a BudgetReport entity
     * @param budgetReportDTO - the BudgetReportDTO being converted
     * @return - BudgetReport Entity
     * @throws ParseException
     */
    public BudgetReport convertToBudgetReport(BudgetReportDTO budgetReportDTO) throws ParseException {

        // creates a new BudgetReport Entity that will be returned from the method
        BudgetReport budgetReport = new BudgetReport();

        // Creates a new SimpleDateFormat object that will help format date fields
        SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");

        // Two date objects are created
        Date creationDate = formatter.parse(budgetReportDTO.getBudgetReportDate());
        Date lastSavedDate = formatter.parse(budgetReportDTO.getBudgetReportLastSaved());

        // sets budgetReport field values
        budgetReport.setBudgetReportName(budgetReportDTO.getBudgetReportName());
        budgetReport.setBudgetReportCreationDate(new Timestamp(creationDate.getTime()));
        budgetReport.setBudgetReportLastSavedDate(new Timestamp(lastSavedDate.getTime()));
        budgetReport.setBudgetReportDescription(budgetReportDTO.getBudgetReportDescription());

        // returns the budgetReport entity
        return budgetReport;
    }

    /**
     * This method converts an ArrayList of BudgetReportDTO's to an ArrayList of BudgetReports
     * @param budgetReportDTOs - the ArrayList of budgetReportDTO's being converted
     * @return - An ArrayList of BudgetReports
     * @throws ParseException
     */
    public ArrayList<BudgetReport> convertToBudgetReports(ArrayList<BudgetReportDTO> budgetReportDTOs) throws ParseException {

        // creates an ArrayList to store BudgetReport entities
        ArrayList<BudgetReport> budgetReports = new ArrayList<>();

        // Creates a SimpleDateFormat object that helps format Dates
        SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");

        // For each loop iterates through the ArrayList of BudgetReportDTO's passed into the method
        for (BudgetReportDTO budgetReportDTO : budgetReportDTOs) {

            // creates a BudgetReport entity to be added to the BudgetReport ArrayList
            BudgetReport budgetReport = new BudgetReport();

            // creates two date objects to store dates
            Date creationDate = formatter.parse(budgetReportDTO.getBudgetReportDate());
            Date lastSavedDate = formatter.parse(budgetReportDTO.getBudgetReportLastSaved());

            // sets the current budgetReport field values
            budgetReport.setBudgetReportName(budgetReportDTO.getBudgetReportName());
            budgetReport.setBudgetReportCreationDate(new Timestamp(creationDate.getTime()));
            budgetReport.setBudgetReportLastSavedDate(new Timestamp(lastSavedDate.getTime()));
            budgetReport.setBudgetReportDescription(budgetReportDTO.getBudgetReportDescription());

            // adds the current budgetReport to the budgetReports ArrayList
            budgetReports.add(budgetReport);

        }

        // returns the ArrayList of BudgetReport Entities
        return budgetReports;
    }
}
