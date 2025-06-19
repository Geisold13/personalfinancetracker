package capstone.personalfinancetracker.app.DTO;

public class IncomeCategoryDTO {

    private String incomeCategoryName;

    public IncomeCategoryDTO(String incomeCategoryName) {
        this.incomeCategoryName = incomeCategoryName;
    }

    public IncomeCategoryDTO() {

    }

    public String getIncomeCategoryName() {
        return incomeCategoryName;
    }

    public void setIncomeCategoryName(String incomeCategoryName) {
        this.incomeCategoryName = incomeCategoryName;
    }
}

