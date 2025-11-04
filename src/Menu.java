import java.util.List;

public class Menu {

    private final String name;
    private final List<MenuItems> menuItems;

    public Menu(String name, List<MenuItems> menuItems) {
        this.name = name;
        this.menuItems = menuItems;
    }

    public String getName() {
        return name;
    }

    public List<MenuItems> getMenuItems() {
        return menuItems;
    }
}