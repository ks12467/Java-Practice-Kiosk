import java.awt.*;
import java.util.List;
import java.util.Scanner;

public class Kiosk {

    private final List<Menu> menu;

    public Kiosk(List<Menu> menu) {
        this.menu = menu;
    }

    public void start() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the Kiosk!");
        while(true) {

            for(int i = 0; i < menu.size(); i++) {
                Menu item = menu.get(i);
                System.out.println((i + 1) + ". " + item.getName());
            }
            System.out.println("0. Exit");
            System.out.println("메뉴를 선택하세요.");

            int choiceNum = sc.nextInt();
            if(choiceNum < 0 || choiceNum > menu.size()) {
                throw new IllegalArgumentException("잘못된 입력입니다.");
            }
            if(choiceNum == 0) {
                System.out.println("이용해주셔서 감사합니다.");
                break;
            }

            List<MenuItems> menuItems = menu.get(choiceNum - 1).getMenuItems();
            for(int i = 0; i < menuItems.size(); i++) {
                MenuItems item = menuItems.get(i);
                System.out.println((i + 1) + ". " + item.getName() + " - $" + item.getPrice() + " - " + item.getDescription());
            }
            System.out.println("0. Back to main menu");
            System.out.println("메뉴를 선택하세요.");

            int menuChoiceNum = sc.nextInt();
            if(menuChoiceNum < 0 || menuChoiceNum > menuItems.size()) {
                throw new IllegalArgumentException("잘못된 입력입니다.");
            }
            if(menuChoiceNum == 0) {
                continue;
            }

            MenuItems selectedItem = menuItems.get(menuChoiceNum - 1);
            System.out.println(selectedItem.getName() + "를 선택하셨습니다.");
        }
    }
}