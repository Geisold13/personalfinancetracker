package capstone.personalfinancetracker.app.Mapper;

import capstone.personalfinancetracker.app.DTO.ExpenseReportDTO;
import capstone.personalfinancetracker.app.Entities.ExpenseReport;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

/**
 * ExpenseReportMapper is a Mapper Class that is responsible for converting between
 * an Entity and its corresponding DTO and vice versa.
 */
@Service
public class ExpenseReportMapper {

    /**
     * This method converts from a ExpenseReport entity to a ExpenseReportDTO
     * @param expenseReport - the ExpenseReport being converted
     * @return - ExpenseReportDTO
     */
    public ExpenseReportDTO convertToExpenseReportDTO(ExpenseReport expenseReport) {

        // creates a ExpenseReportDTO that will be returned
        ExpenseReportDTO expenseReportDTO = new ExpenseReportDTO();

        // Creates a SimpleDateFormat object to help format report date and last saved and two String are created to store the formatted dates
        SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
        String formattedReportDate = formatter.format(expenseReport.getExpenseReportCreationDate());
        String formattedReportLastSavedDate = formatter.format(expenseReport.getExpenseReportLastSavedDate());

        // sets expenseReportDTO fields using the field data from the expenseReport entity
        expenseReportDTO.setExpenseReportId(expenseReport.getExpenseReportId());
        expenseReportDTO.setExpenseReportName(expenseReport.getExpenseReportName());
        expenseReportDTO.setExpenseReportDate(formattedReportDate);
        expenseReportDTO.setExpenseReportLastSaved(formattedReportLastSavedDate);
        expenseReportDTO.setExpenseReportDescription(expenseReport.getExpenseReportDescription());

        // returns the new expenseReportDTO
        return expenseReportDTO;

    }

    /**
     * This method converts an ArrayList of ExpenseReports to an ArrayList of ExpenseReportDTOs
     * @param expenseReports - the ArrayList of ExpenseReport's being converted
     * @return - ExpenseReportDTO ArrayList
     */
    public ArrayList<ExpenseReportDTO> convertToExpenseReportDTOs(ArrayList<ExpenseReport> expenseReports) {

        // creates an ArrayList of ExpenseReportDTOs that will be returned from the method
        ArrayList<ExpenseReportDTO> expenseReportDTOs = new ArrayList<>();

        // creates a SimpleDateFormat object that will help format date fields
        SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");

        // For each loop that iterates through each ExpenseReport passed into the method
        for (ExpenseReport expenseReport : expenseReports) {

            // Creates a ExpenseReportDTO that will be added to the ArrayList of ExpenseReportDTO's
            ExpenseReportDTO expenseReportDTO = new ExpenseReportDTO();

            // Creates two strings that will store the formatted ReportDate and ReportLastSavedDate fields
            String formattedReportDate = formatter.format(expenseReport.getExpenseReportCreationDate());
            String formattedReportLastSavedDate = formatter.format(expenseReport.getExpenseReportLastSavedDate());

            // sets the current expenseReportDTO fields using the field data from the current expenseReport entity
            expenseReportDTO.setExpenseReportId(expenseReport.getExpenseReportId());
            expenseReportDTO.setExpenseReportName(expenseReport.getExpenseReportName());
            expenseReportDTO.setExpenseReportDate(formattedReportDate);
            expenseReportDTO.setExpenseReportLastSaved(formattedReportLastSavedDate);
            expenseReportDTO.setExpenseReportDescription(expenseReport.getExpenseReportDescription());

            // adds the current expenseReportDTO to the expenseReportDTO's ArrayList
            expenseReportDTOs.add(expenseReportDTO);
        }

        // returns the expenseReportDTO's ArrayList
        return expenseReportDTOs;
    }

    /**
     * This method converts a ExpenseReportDTO to a ExpenseReport entity
     * @param expenseReportDTO - the ExpenseReportDTO being converted
     * @return - ExpenseReport Entity
     * @throws ParseException
     */
    public ExpenseReport convertToExpenseReport(ExpenseReportDTO expenseReportDTO) throws ParseException {

        // creates a new ExpenseReport Entity that will be returns from the method
        ExpenseReport expenseReport = new ExpenseReport();

        // Creates a new SimpleDateFormat object that will help format date fields
        SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");

        // Two date objects are created
        Date creationDate = formatter.parse(expenseReportDTO.getExpenseReportDate());
        Date lastSavedDate = formatter.parse(expenseReportDTO.getExpenseReportLastSaved());

        // sets expenseReport field values
        expenseReport.setExpenseReportName(expenseReportDTO.getExpenseReportName());
        expenseReport.setExpenseReportCreationDate(new Timestamp(creationDate.getTime()));
        expenseReport.setExpenseReportLastSavedDate(new Timestamp(lastSavedDate.getTime()));
        expenseReport.setExpenseReportDescription(expenseReportDTO.getExpenseReportDescription());

        // returns the expenseReport entity
        return expenseReport;

    }

    /**
     * This method converts an ArrayList of ExpenseReportDTO's to an ArrayList of BudgetReports
     * @param expenseReportDTOs - the ArrayList of expenseReportDTO's being converted
     * @return - An ArrayList of ExpenseReports
     * @throws ParseException
     */
    public ArrayList<ExpenseReport> convertToExpenseReports(ArrayList<ExpenseReportDTO> expenseReportDTOs) throws ParseException {

        // creates an ArrayList to store ExpenseReport entities
        ArrayList<ExpenseReport> expenseReports = new ArrayList<>();

        // Creates a SimpleDateFormat object that helps format Dates
        SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");

        // For each loop iterates through the ArrayList of ExpenseReportDTO's passed into the method
        for (ExpenseReportDTO expenseReportDTO : expenseReportDTOs) {

            // creates a ExpenseReport entity to be added to the ExpenseReport ArrayList
            ExpenseReport expenseReport = new ExpenseReport();

            // creates two date objects to store dates
            Date creationDate = formatter.parse(expenseReportDTO.getExpenseReportDate());
            Date lastSavedDate = formatter.parse(expenseReportDTO.getExpenseReportLastSaved());

            // sets the current expenseReport field values
            expenseReport.setExpenseReportName(expenseReportDTO.getExpenseReportName());
            expenseReport.setExpenseReportCreationDate(new Timestamp(creationDate.getTime()));
            expenseReport.setExpenseReportLastSavedDate(new Timestamp(lastSavedDate.getTime()));
            expenseReport.setExpenseReportDescription(expenseReportDTO.getExpenseReportDescription());

            // adds the current expenseReport to the expenseReports ArrayList
            expenseReports.add(expenseReport);

        }

        // returns the ArrayList of ExpenseReport Entities
        return expenseReports;
    }
}

