package capstone.personalfinancetracker.app.Payload.Response;

import java.util.ArrayList;

public class CategoriesResponse<T> {

    private ArrayList<T> categories;
    private String message;

    public CategoriesResponse(ArrayList<T> categories) {
        this.categories = categories;
    }

    public CategoriesResponse(String message) {
        this.message = message;
    }

    public CategoriesResponse() {

    }

    public ArrayList<T> getCategories() {
        return categories;
    }

    public void setCategories(ArrayList<T> categories) {
        this.categories = categories;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

}
