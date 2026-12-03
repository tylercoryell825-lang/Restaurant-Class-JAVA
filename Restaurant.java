Void Main {
    
public class Restaurant {

    // Private data fields
    private String name;
    private String cuisine;
    private double rating;

    // Constructor
    public Restaurant(String name, String cuisine, double rating) {
        this.name = name;
        this.cuisine = cuisine;
        this.rating = rating;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getCuisine() {
        return cuisine;
    }

    public double getRating() {
        return rating;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setCuisine(String cuisine) {
        this.cuisine = cuisine;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    // toString method
    @Override
    public String toString() {
        return "Restaurant Name: " + name +
               "\nCuisine Type: " + cuisine +
               "\nRating: " + rating;
    }
}
}
