import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Bai1_QuanLyDiem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap vao so luong sinh vien: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("So luong sinh vien khong hop le!");
            return;
        }
        List<Double> danhsachdiem = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            System.out.print("Nhap diem sinh vien " + (i + 1) + ": ");
            double diem = sc.nextDouble();
            danhsachdiem.add(diem);
        }
        double max = danhsachdiem.get(0);
        double min = danhsachdiem.get(0);
        double tong = 0;
        int diemgioi = 0;

        for (int i = 0; i < danhsachdiem.size(); i++) {

            double diem = danhsachdiem.get(i);

            if (diem > max) {
                max = diem;
            }

            if (diem < min) {
                min = diem;
            }

            if (diem >= 8.5) {
                diemgioi++;
            }

            tong += diem;
        }

        double trungbinh = tong / n;

        System.out.println("Diem cao nhat la: " + max);
        System.out.println("Diem thap nhat la: " + min);
        System.out.println("Diem trung binh la: " + trungbinh);
        System.out.println("So sinh vien dat loai gioi la: " + diemgioi);

        for (int i = 0; i < danhsachdiem.size() - 1; i++) {
            for (int j = i + 1; j < danhsachdiem.size(); j++) {
                if (danhsachdiem.get(i) < danhsachdiem.get(j)) {
                    double temp = danhsachdiem.get(i);
                    danhsachdiem.set(i, danhsachdiem.get(j));
                    danhsachdiem.set(j, temp);
                }
            }
        }
        System.out.println("Danh sach diem sau khi sap xep giam dan:");
        for (int i = 0; i < danhsachdiem.size(); i++) {
            System.out.println(danhsachdiem.get(i));
        }

        sc.close();
    }
}