import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Menu burgerMenu = new Menu("Burgers", new ArrayList<>(
                List.of(
                        new MenuItems("Classic Burger", 5.99, "A classic beef burger with lettuce, tomato, and cheese."),
                        new MenuItems("Chicken Burger", 6.49, "Grilled chicken breast with mayo and pickles."),
                        new MenuItems("Veggie Burger", 5.49, "A delicious veggie patty with avocado and sprouts.")
                ))
        );

        Menu drinkMenu = new Menu("Drinks", new ArrayList<>(
                List.of(
                        new MenuItems("Soda", 1.99, "A refreshing carbonated drink."),
                        new MenuItems("Coffee", 2.49, "Freshly brewed hot coffee."),
                        new MenuItems("Smoothie", 3.99, "A healthy fruit smoothie.")
                ))
        );

        Menu dessertMenu = new Menu("Desserts", new ArrayList<>(
                List.of(
                        new MenuItems("Ice Cream", 2.99, "Creamy vanilla ice cream scoop."),
                        new MenuItems("Cake", 3.49, "A slice of rich chocolate cake."),
                        new MenuItems("Pie", 2.99, "Homemade apple pie slice.")
                ))
        );

        Kiosk kiosk = new Kiosk(List.of(burgerMenu, drinkMenu, dessertMenu));
        kiosk.start();
    }
}