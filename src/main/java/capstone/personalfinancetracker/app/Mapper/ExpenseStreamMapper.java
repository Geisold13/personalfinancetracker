package capstone.personalfinancetracker.app.Mapper;

import capstone.personalfinancetracker.app.DTO.ExpenseStreamDTO;
import capstone.personalfinancetracker.app.Entities.ExpenseReport;
import capstone.personalfinancetracker.app.Entities.ExpenseStream;
import capstone.personalfinancetracker.app.Entities.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

/**
 * ExpenseStreamMapper is a Mapper Java Class that helps convert between a ExpenseStream Entity
 * and its corresponding BudgetStreamDTO and vice versa.
 */
@Service
public class ExpenseStreamMapper {

    /**
     * This method is responsible for converting from a ExpenseStream entity to a ExpenseStreamDTO
     * @param expenseStream - the expenseStream being converted
     * @return - ExpenseStreamDTO
     */
    public ExpenseStreamDTO converToExpenseStreamDTO(ExpenseStream expenseStream) {

        // Creates a ExpenseStreamDTO that will be returned by the method
        ExpenseStreamDTO expenseStreamDTO = new ExpenseStreamDTO();

        // sets expenseStreamDTO fields to the corresponding fields provided by the expenseStream entity being passed into the method
        expenseStreamDTO.setExpenseStreamId(expenseStream.getExpenseStreamId());
        expenseStreamDTO.setExpenseStreamName(expenseStream.getExpenseStreamName());
        expenseStreamDTO.setExpenseStreamAmount(expenseStream.getExpenseStreamAmount());
        expenseStreamDTO.setExpenseStreamDate(expenseStream.getExpenseStreamDate());
        expenseStreamDTO.setExpenseStreamCategory(expenseStream.getExpenseStreamCategory());
        expenseStreamDTO.setExpenseStreamDescription(expenseStream.getExpenseStreamDescription());

        // returns the expenseStreamDTO
        return expenseStreamDTO;
    }

    /**
     * This method converts an ArrayList of ExpenseStream entities to an ArrayList of expenseStreamDTO's
     * @param expenseStreams - the ArrayList of ExpenseStream entities being passed into the method
     * @return - an ArrayList of ExpenseStreamDTO's
     */
    public ArrayList<ExpenseStreamDTO> convertToExpenseStreamDTOs(ArrayList<ExpenseStream> expenseStreams) {

        // creates an ArrayList of ExpenseStreamDTO's that will be returned by the method
        ArrayList<ExpenseStreamDTO> expenseStreamDTOs = new ArrayList<>();

        // for each loop iterates through each ExpenseStream in the expenseStreams ArrayList passed into the method
        for (ExpenseStream expenseStream : expenseStreams) {

            // creates expenseStreamDTO that will be added to the expenseStreamDTO's ArrayList
            ExpenseStreamDTO expenseStreamDTO = new ExpenseStreamDTO();

            // sets the current expenseStreamDTO's fields to the fields provided by the current ExpenseStream entity
            expenseStreamDTO.setExpenseStreamId(expenseStream.getExpenseStreamId());
            expenseStreamDTO.setExpenseStreamName(expenseStream.getExpenseStreamName());
            expenseStreamDTO.setExpenseStreamAmount(expenseStream.getExpenseStreamAmount());
            expenseStreamDTO.setExpenseStreamDate(expenseStream.getExpenseStreamDate());
            expenseStreamDTO.setExpenseStreamCategory(expenseStream.getExpenseStreamCategory());
            expenseStreamDTO.setExpenseStreamDescription(expenseStream.getExpenseStreamDescription());

            // adds the current expenseStreamDTO to the expenseStreamDTO's ArrayList
            expenseStreamDTOs.add(expenseStreamDTO);
        }

        // returns the expenseStreamDTO's ArrayList
        return expenseStreamDTOs;
    }


    /**
     * This method converts a ExpenseStreamDTO to a ExpenseStream Entity
     * @param expenseStreamDTO - the ExpenseStreamDTO being converted
     * @param report - the report that the expenseStream resides in
     * @param authUser - the user that is tied to the ExpenseStream
     * @return - ExpenseStream entity
     */
    public ExpenseStream converToExpenseStream(ExpenseStreamDTO expenseStreamDTO, ExpenseReport report, User authUser) {

        // creates a ExpenseStream that will be returned by the method
        ExpenseStream expenseStream = new ExpenseStream();

        // sets the expenseStream's fields to the fields provided by the expenseStreamDTO passed into the method
        expenseStream.setExpenseStreamName(expenseStreamDTO.getExpenseStreamName());
        expenseStream.setExpenseStreamAmount(expenseStreamDTO.getExpenseStreamAmount());
        expenseStream.setExpenseStreamDate(expenseStreamDTO.getExpenseStreamDate());
        expenseStream.setExpenseStreamCategory(expenseStreamDTO.getExpenseStreamCategory());
        expenseStream.setExpenseStreamDescription(expenseStreamDTO.getExpenseStreamDescription());

        // sets the expenseStream report and authUser by using the fields passed into the method
        expenseStream.setExpenseReport(report);
        expenseStream.setExpenseStreamUser(authUser);

        // returns the expenseStream entity
        return expenseStream;
    }

    /**
     * This method converts an ArrayList of ExpenseStreamDTO's to an ArrayList of ExpenseStream entities
     * @param expenseStreamDTOs - the ArrayList of ExpenseStreamDTO's being converted
     * @param report - the report tied to the ExpenseStream's
     * @param authUser - the user tied to the ExpenseStream's
     * @return - ArrayList of ExpenseStream entities
     */
    public ArrayList<ExpenseStream> convertToExpenseStreams(ArrayList<ExpenseStreamDTO> expenseStreamDTOs, ExpenseReport report, User authUser) {

        // creates an ArrayList of ExpenseStream's that will be returned by the method
        ArrayList<ExpenseStream> expenseStreams = new ArrayList<>();

        // For each loop that iterates though an ArrayList of each ExpenseStreamDTO passed into the method
        for (ExpenseStreamDTO expenseStreamDTO : expenseStreamDTOs) {

            // Creates an ExpenseStream that will be added to the expenseStreams ArrayList
            ExpenseStream expenseStream = new ExpenseStream();

            // sets the current expenseStream's fields using the fields provided by the current budgetStreamDTO passed in the ArrayList passed into the method
            expenseStream.setExpenseStreamName(expenseStreamDTO.getExpenseStreamName());
            expenseStream.setExpenseStreamAmount(expenseStreamDTO.getExpenseStreamAmount());
            expenseStream.setExpenseStreamDate(expenseStreamDTO.getExpenseStreamDate());
            expenseStream.setExpenseStreamCategory(expenseStreamDTO.getExpenseStreamCategory());
            expenseStream.setExpenseStreamDescription(expenseStreamDTO.getExpenseStreamDescription());

            // sets the report and user, using the fields passed into the method
            expenseStream.setExpenseReport(report);
            expenseStream.setExpenseStreamUser(authUser);

            // adds the current expenseStream to the expenseStreams ArrayList
            expenseStreams.add(expenseStream);
        }

        // returns the expenseStreams ArrayList
        return expenseStreams;
    }
}
