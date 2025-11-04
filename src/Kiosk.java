import java.awt.*;
import java.util.List;
import java.util.Scanner;

public class Kiosk {
    private final List<Menu> menus;

    public Kiosk(List<Menu> menu) {
        this.menus = menu;
    }

    public void start() {

        Scanner sc = new Scanner(System.in);

        while (true) {
            for (int i = 0; i < menus.size(); i++) {
                Menu menu = menus.get(i);
                System.out.println(i + 1 + ". " + menu.getName());
            }
            System.out.println("0. 종료   | 종료\n");
            System.out.println("메뉴를 선택하세요");


            int selectedMenu = sc.nextInt();
            System.out.println("선택한 메뉴: " + selectedMenu);

            if (selectedMenu < 0 || selectedMenu > menus.size()) {
                throw new IllegalArgumentException("잘못된 메뉴 선택입니다.");
            }
            if (selectedMenu == 0) {
                System.out.println("키오스크를 종료합니다.");
                break;
            }

            List<MenuItems> menu = menus.get(selectedMenu - 1).getItems();

            for(int i = 0; i < menu.size(); i++) {
                MenuItems menuItem = menu.get(i);
                System.out.println((i + 1) + ". " + menuItem.getName() + "   | W " + menuItem.getPrice() + " | " + menuItem.getDescription());
            }
            System.out.println("0. 뒤로가기\n");
            System.out.println("메뉴를 선택하세요");

            int menuItemChoice = sc.nextInt();
            if (menuItemChoice == 0) {
                continue;
            }
            if (menuItemChoice <= 0 || menuItemChoice > menu.size()) {
                throw new IllegalArgumentException("잘못된 입력입니다.");
            }

            // 입력 받은 숫자가 올바르다면 인덱스로 활용해서 접근하기
            MenuItems selectedItem = menu.get(menuItemChoice - 1);
            System.out.println(selectedItem.getName() + "를 선택하셨습니다.");
        }
    }
}

