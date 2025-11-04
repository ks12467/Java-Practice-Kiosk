import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Menu burgers = new Menu("BURGERS",
                new ArrayList<>(
                        List.of(
                                new MenuItems("ShackBurger", 6.5, "토마토, 양상추, 쉑소스가 토핑된 치즈버거"),
                                new MenuItems("SmokeBurger", 8.5, "베이컨, 체리 페퍼에 쉑소스가 토핑된 치즈버거"),
                                new MenuItems("CheeseBurger", 5.5, "포테이토 번과 비프패티, 치즈가 토핑된 치즈버거"),
                                new MenuItems("Hamburger", 4.5, "비프패티를 기반으로 야채가 들어간 기본버거")
                        )
                )
        );
        Menu drinks = new Menu("DRINKS", new ArrayList<>(
                List.of(
                        new MenuItems("Coke", 1.5, "콜라"),
                        new MenuItems("Sprite", 1.5, "스프라이트"),
                        new MenuItems("Fanta", 1.5, "환타"),
                        new MenuItems("Lemonade", 2.0, "레몬에이드")
                )
        ));
        Menu deserts = new Menu("DESERTS", new ArrayList<>(
                List.of(
                        new MenuItems("ShackSundae", 3.5, "초코, 바닐라 아이스크림에 월넛, 쉑소스가 들어간 선데이"),
                        new MenuItems("ShackShake", 4.0, "초코, 바닐라, 카라멜 세가지 맛 중 선택 가능한 밀크쉐이크")
                )
        ));

        Kiosk kiosk = new Kiosk(
                List.of(burgers, drinks, deserts)
        );
        kiosk.start();
    }
}
