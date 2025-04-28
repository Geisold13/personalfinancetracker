package capstone.personalfinancetracker.app.Mapper;

import capstone.personalfinancetracker.app.DTO.BudgetStreamDTO;
import capstone.personalfinancetracker.app.Entities.BudgetReport;
import capstone.personalfinancetracker.app.Entities.BudgetStream;
import capstone.personalfinancetracker.app.Entities.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

/**
 * BudgetStreamMapper is a Mapper Java Class that helps convert between a BudgetStream Entity
 * and its corresponding BudgetStreamDTO and vice versa.
 */
@Service
public class BudgetStreamMapper {

    /**
     * This method is responsible for converting from a BudgetStream entity to a BudgetStreamDTO.
     * @param budgetStream - the budgetStream being converted
     * @return - BudgetStreamDTO
     */
    public BudgetStreamDTO converToBudgetStreamDTO(BudgetStream budgetStream) {

        // Creates a BudgetStreamDTO that will be returned by the method
        BudgetStreamDTO budgetStreamDTO = new BudgetStreamDTO();

        // sets budgetStreamDTO fields to the corresponding fields provided by the budgetStream entity being passed into the method
        budgetStreamDTO.setBudgetStreamId(budgetStream.getBudgetStreamId());
        budgetStreamDTO.setBudgetStreamName(budgetStream.getBudgetStreamName());
        budgetStreamDTO.setBudgetStreamAmount(budgetStream.getBudgetStreamAmount());
        budgetStreamDTO.setBudgetStreamCategory(budgetStream.getBudgetStreamCategory());
        budgetStreamDTO.setBudgetStreamDescription(budgetStream.getBudgetStreamDescription());

        // returns the budgetStreamDTO
        return budgetStreamDTO;
    }

    /**
     * This method converts an ArrayList of BudgetStream entities to an ArrayList of BudgetStreamDTO's
     * @param budgetStreams - the ArrayList of BudgetStream entities being passed into the method
     * @return - an ArrayList of BudgetStreamDTO's
     */
    public ArrayList<BudgetStreamDTO> convertToBudgetStreamDTOs(ArrayList<BudgetStream> budgetStreams) {

        // creates an ArrayList of BudgetStreamDTO's that will be returned by the method
        ArrayList<BudgetStreamDTO> budgetStreamDTOs = new ArrayList<>();

        // for each loop iterates through each BudgetStream in the budgetStreams ArrayList passed into the method
        for (BudgetStream budgetStream : budgetStreams) {

            // creates budgetStreamDTO that will be added to the budgetStreamDTO's ArrayList
            BudgetStreamDTO budgetStreamDTO = new BudgetStreamDTO();

            // sets the current budgetStreamDTO's fields to the fields provided by the current BudgetStream entity
            budgetStreamDTO.setBudgetStreamId(budgetStream.getBudgetStreamId());
            budgetStreamDTO.setBudgetStreamName(budgetStream.getBudgetStreamName());
            budgetStreamDTO.setBudgetStreamAmount(budgetStream.getBudgetStreamAmount());
            budgetStreamDTO.setBudgetStreamCategory(budgetStream.getBudgetStreamCategory());
            budgetStreamDTO.setBudgetStreamDescription(budgetStream.getBudgetStreamDescription());

            // adds the current budgetStreamDTO to the budgetStreamDTO's ArrayList
            budgetStreamDTOs.add(budgetStreamDTO);
        }

        // returns the budgetStreamDTO's ArrayList
        return budgetStreamDTOs;
    }

    /**
     * This method converts a BudgetStreamDTO to a BudgetStream Entity
     * @param budgetStreamDTO - the BudgetStreamDTO being converted
     * @param report - the report that the BudgetStream resides in
     * @param authUser - the user that is tied to the BudgetStream
     * @return - BudgetStream entity
     */
    public BudgetStream convertToBudgetStream(BudgetStreamDTO budgetStreamDTO, BudgetReport report, User authUser) {

        // creates a BudgetStream that will be returned by the method
        BudgetStream budgetStream = new BudgetStream();

        // sets the budgetStream's fields to the fields provided by the budgetStreamDTO passed into the method
        budgetStream.setBudgetStreamName(budgetStreamDTO.getBudgetStreamName());
        budgetStream.setBudgetStreamAmount(budgetStreamDTO.getBudgetStreamAmount());
        budgetStream.setBudgetStreamCategory(budgetStreamDTO.getBudgetStreamCategory());
        budgetStream.setBudgetStreamDescription(budgetStreamDTO.getBudgetStreamDescription());

        // sets the budgetStream report and authUser by using the fields passed into the method
        budgetStream.setBudgetReport(report);
        budgetStream.setBudgetStreamUser(authUser);

        // returns the budgetStream entity
        return budgetStream;
    }

    /**
     * This method converts an ArrayList of BudgetStreamDTO's to an ArrayList of BudgetStream entities.
     * @param budgetStreamDTOs - the ArrayList of BudgetStreamDTO's being converted
     * @param report - the report tied to the BudgetStream's
     * @param authUser - the user tied to the BudgetStream's
     * @return - ArrayList of BudgetStream entities
     */
    public ArrayList<BudgetStream> convertToBudgetStreams(ArrayList<BudgetStreamDTO> budgetStreamDTOs, BudgetReport report, User authUser) {

        // creates an ArrayList of BudgetStream's that will be returned by the method
        ArrayList<BudgetStream> budgetStreams = new ArrayList<>();

        // For each loop that iterates through an ArrayList of each BudgetStreamDTO passed into the method
        for (BudgetStreamDTO budgetStreamDTO : budgetStreamDTOs) {

            // Creates a BudgetStream that will be added to the budgetStreams ArrayList
            BudgetStream budgetStream = new BudgetStream();

            // sets the current budgetStream's fields using the fields provided by the current budgetStreamDTO passed in the ArrayList passed into the method
            budgetStream.setBudgetStreamName(budgetStreamDTO.getBudgetStreamName());
            budgetStream.setBudgetStreamAmount(budgetStreamDTO.getBudgetStreamAmount());
            budgetStream.setBudgetStreamCategory(budgetStreamDTO.getBudgetStreamCategory());
            budgetStream.setBudgetStreamDescription(budgetStreamDTO.getBudgetStreamDescription());

            // sets the report and user, using the fields passed into the method
            budgetStream.setBudgetReport(report);
            budgetStream.setBudgetStreamUser(authUser);

            // adds the current budgetStream to the budgetStreams ArrayList
            budgetStreams.add(budgetStream);
        }

        // returns the budgetStreams ArrayList
        return budgetStreams;
    }
}
