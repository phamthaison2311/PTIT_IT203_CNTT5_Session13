package DemoSS13;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> number = new ArrayList<>();
        // Thêm
        number.add(1);
        number.add(2);
        number.add(3);
        System.out.println("Sau khi thêm ");
        System.out.println(number);
        // Xóa
        number.remove(1);
        System.out.println("Sau khi xóa");
        System.out.println(number);
        // Cập nhật
        number.set(1,2);
        System.out.println("Sau khi cập nhật");
        System.out.println(number);

        //LINKEDLIST
        List<String> fullName = new LinkedList<>();
        fullName.addLast("Bùi Văn Phương");
        fullName.addFirst("Nguyễn Thanh Tùng");
        System.out.println(fullName);


        // Danh sách động vâ yêu thích
        List<Animal> myFood = new ArrayList<>();
        Animal fish = new Animal("Cá", "Cá vàng", true);
        myFood.add(fish);

        Animal gozila = new Animal("Vượn", "Vượn đít đỏ", false);
        myFood.add(gozila);

        for (int i = 0; i < myFood.size(); i++) {
            System.out.println(myFood.get(i));
        }

        for (Animal e : myFood) {
            System.out.println(e);
        }


    }
}
