import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Menu {

    private final String name;
    private final List<MenuItems> items;

    public Menu(String name, List<MenuItems> items) {
        this.name = name;
        this.items = items;
    }

    public String getName() {
        return name;
    }
    public List<MenuItems> getItems() {
        return items;
    }
}
