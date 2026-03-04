import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;

public class Bai2_ThongKeHashtag {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap cac hashtag (cach nhau boi dau phay): ");
        String input = sc.nextLine();

        if (input.trim().isEmpty()) {
            System.out.println("Du lieu dau vao trong");
            return;
        }

        Map<String, Integer> map = new HashMap<>();
        String[] hashtags = input.split(",");

        for (int i = 0; i < hashtags.length; i++) {

            String tag = hashtags[i].trim().toLowerCase();
            if (map.containsKey(tag)) {
                int soLan = map.get(tag);
                map.put(tag, soLan + 1);
            } else {
                map.put(tag, 1);
            }
        }

        System.out.println("Thong ke so lan xuat hien:");
        for (String key : map.keySet()) {
            System.out.println(key + " : " + map.get(key));
        }

        System.out.print("Nhap hashtag can tra cuu: ");
        String tim = sc.nextLine().trim().toLowerCase();

        if (map.containsKey(tim)) {
            System.out.println("So lan xuat hien: " + map.get(tim));
        } else {
            System.out.println("Hashtag khong ton tai");
        }
        sc.close();
    }
}