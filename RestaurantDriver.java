import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class RestaurantDriver {

    public static void main(String[] args) throws FileNotFoundException {

        ArrayList<Restaurant> restaurants = new ArrayList<>();

        loadRestaurants(restaurants);

        printRandomRestaurant(restaurants);
    }

    public static void loadRestaurants(ArrayList<Restaurant> restaurants)
            throws FileNotFoundException {

        File file = new File("restaurants.txt");
        Scanner fileScanner = new Scanner(file);

        while (fileScanner.hasNextLine()) {

            String name = fileScanner.nextLine();
            String cuisine = fileScanner.nextLine();
            double rating = Double.parseDouble(fileScanner.nextLine());

            Restaurant restaurant =
                    new Restaurant(name, cuisine, rating);

            restaurants.add(restaurant);
        }

        fileScanner.close();
    }

    public static void printRandomRestaurant(
            ArrayList<Restaurant> restaurants) {

        Random random = new Random();

        int index = random.nextInt(restaurants.size());

        System.out.println("Random Restaurant:");
        System.out.println(restaurants.get(index));
    }
}
