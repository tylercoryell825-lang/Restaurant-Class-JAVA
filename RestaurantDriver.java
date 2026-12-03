import java.util.ArrayList;
import java.util.Scanner;

public class RestaurantDriver {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // ArrayList to store Restaurant objects
        ArrayList<Restaurant> restaurants = new ArrayList<>();

        System.out.print("How many restaurants would you like to enter? ");
        int numRestaurants = input.nextInt();
        input.nextLine(); // clear newline

        for (int i = 1; i <= numRestaurants; i++) {

            System.out.println("\nRestaurant #" + i);

            System.out.print("Enter restaurant name: ");
            String name = input.nextLine();

            System.out.print("Enter cuisine type: ");
            String cuisine = input.nextLine();

            System.out.print("Enter rating: ");
            double rating = input.nextDouble();
            input.nextLine(); // clear newline

            // Instantiate Restaurant object
            Restaurant restaurant =
                    new Restaurant(name, cuisine, rating);

            // Add object to ArrayList
            restaurants.add(restaurant);
        }

        System.out.println("\n----- RESTAURANT LIST -----");

        // Display all restaurants using toString()
        for (Restaurant restaurant : restaurants) {
            System.out.println(restaurant);
            System.out.println("--------------------------");
        }

        input.close();
    }
}
