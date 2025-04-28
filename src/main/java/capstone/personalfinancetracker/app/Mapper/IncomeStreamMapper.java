package capstone.personalfinancetracker.app.Mapper;

import capstone.personalfinancetracker.app.DTO.IncomeStreamDTO;
import capstone.personalfinancetracker.app.Entities.IncomeReport;
import capstone.personalfinancetracker.app.Entities.IncomeStream;
import capstone.personalfinancetracker.app.Entities.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

/**
 * IncomeStreamMapper is a Mapper Java Class that helps convert between a IncomeStream Entity
 * and its corresponding BudgetStreamDTO and vice versa.
 */
@Service
public class IncomeStreamMapper {

    /**
     * This method is responsible for converting from a IncomeStream entity to a IncomeStreamDTO
     * @param incomeStream - the incomeStream being converted
     * @return - IncomeStreamDTO
     */
    public IncomeStreamDTO converToIncomeStreamDTO(IncomeStream incomeStream) {

        // Creates a IncomeStreamDTO that will be returned by the method
        IncomeStreamDTO incomeStreamDTO = new IncomeStreamDTO();

        // sets incomeStreamDTO fields to the corresponding fields provided by the incomeStream entity being passed into the method
        incomeStreamDTO.setIncomeStreamId(incomeStream.getIncomeStreamId());
        incomeStreamDTO.setIncomeStreamName(incomeStream.getIncomeStreamName());
        incomeStreamDTO.setIncomeStreamAmount(incomeStream.getIncomeStreamAmount());
        incomeStreamDTO.setIncomeStreamDate(incomeStream.getIncomeStreamDate());
        incomeStreamDTO.setIncomeStreamCategory(incomeStream.getIncomeStreamCategory());
        incomeStreamDTO.setIncomeStreamDescription(incomeStream.getIncomeStreamDescription());

        // returns the incomeStreamDTO
        return incomeStreamDTO;
    }

    /**
     * This method converts an ArrayList of IncomeStream entities to an ArrayList of incomeStreamDTO's
     * @param incomeStreams - the ArrayList of IncomeStream entities being passed into the method
     * @return - an ArrayList of IncomeStreamDTO's
     */
    public ArrayList<IncomeStreamDTO> convertToIncomeStreamDTOs(ArrayList<IncomeStream> incomeStreams) {

        // creates an ArrayList of IncomeStreamDTO's that will be returned by the method
        ArrayList<IncomeStreamDTO> incomeStreamDTOs = new ArrayList<>();

        // for each loop iterates through each IncomeStream in the incomeStreams ArrayList passed into the method
        for (IncomeStream incomeStream : incomeStreams) {

            // creates incomeStreamDTO that will be added to the incomeStreamDTO's ArrayList
            IncomeStreamDTO incomeStreamDTO = new IncomeStreamDTO();

            // sets the current incomeStreamDTO's fields to the fields provided by the current IncomeStream entity
            incomeStreamDTO.setIncomeStreamId(incomeStream.getIncomeStreamId());
            incomeStreamDTO.setIncomeStreamName(incomeStream.getIncomeStreamName());
            incomeStreamDTO.setIncomeStreamAmount(incomeStream.getIncomeStreamAmount());
            incomeStreamDTO.setIncomeStreamDate(incomeStream.getIncomeStreamDate());
            incomeStreamDTO.setIncomeStreamCategory(incomeStream.getIncomeStreamCategory());
            incomeStreamDTO.setIncomeStreamDescription(incomeStream.getIncomeStreamDescription());

            // adds the current incomeStreamDTO to the incomeStreamDTO's ArrayList
            incomeStreamDTOs.add(incomeStreamDTO);
        }

        // returns the incomeStreamDTO's ArrayList
        return incomeStreamDTOs;
    }


    /**
     * This method converts a IncomeStreamDTO to a IncomeStream Entity
     * @param incomeStreamDTO - the IncomeStreamDTO being converted
     * @param report - the report that the incomeStream resides in
     * @param authUser - the user that is tied to the IncomeStream
     * @return - IncomeStream entity
     */
    public IncomeStream converToIncomeStream(IncomeStreamDTO incomeStreamDTO, IncomeReport report, User authUser) {

        // creates a IncomeStream that will be returned by the method
        IncomeStream incomeStream = new IncomeStream();

        // sets the incomeStream's fields to the fields provided by the incomeStreamDTO passed into the method
        incomeStream.setIncomeStreamName(incomeStreamDTO.getIncomeStreamName());
        incomeStream.setIncomeStreamAmount(incomeStreamDTO.getIncomeStreamAmount());
        incomeStream.setIncomeStreamDate(incomeStreamDTO.getIncomeStreamDate());
        incomeStream.setIncomeStreamCategory(incomeStreamDTO.getIncomeStreamCategory());
        incomeStream.setIncomeStreamDescription(incomeStreamDTO.getIncomeStreamDescription());

        // sets the incomeStream report and authUser by using the fields passed into the method
        incomeStream.setIncomeReport(report);
        incomeStream.setIncomeStreamUser(authUser);

        // returns the incomeStream entity
        return incomeStream;
    }

    /**
     * This method converts an ArrayList of IncomeStreamDTO's to an ArrayList of IncomeStream entities
     * @param incomeStreamDTOs - the ArrayList of IncomeStreamDTO's being converted
     * @param report - the report tied to the IncomeStream's
     * @param authUser - the user tied to the IncomeStream's
     * @return - ArrayList of IncomeStream entities
     */
    public ArrayList<IncomeStream> convertToIncomeStreams(ArrayList<IncomeStreamDTO> incomeStreamDTOs, IncomeReport report, User authUser) {

        // creates an ArrayList of IncomeStream's that will be returned by the method
        ArrayList<IncomeStream> incomeStreams = new ArrayList<>();

        // For each loop that iterates though an ArrayList of each IncomeStreamDTO passed into the method
        for (IncomeStreamDTO incomeStreamDTO : incomeStreamDTOs) {

            // Creates an IncomeStream that will be added to the incomeStreams ArrayList
            IncomeStream incomeStream = new IncomeStream();

            // sets the current incomeStream's fields using the fields provided by the current budgetStreamDTO passed in the ArrayList passed into the method
            incomeStream.setIncomeStreamName(incomeStreamDTO.getIncomeStreamName());
            incomeStream.setIncomeStreamAmount(incomeStreamDTO.getIncomeStreamAmount());
            incomeStream.setIncomeStreamDate(incomeStreamDTO.getIncomeStreamDate());
            incomeStream.setIncomeStreamCategory(incomeStreamDTO.getIncomeStreamCategory());
            incomeStream.setIncomeStreamDescription(incomeStreamDTO.getIncomeStreamDescription());

            // sets the report and user, using the fields passed into the method
            incomeStream.setIncomeReport(report);
            incomeStream.setIncomeStreamUser(authUser);

            // adds the current incomeStream to the incomeStreams ArrayList
            incomeStreams.add(incomeStream);
        }

        // returns the incomeStreams ArrayList
        return incomeStreams;
    }
}
