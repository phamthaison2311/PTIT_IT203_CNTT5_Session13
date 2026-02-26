package BTTH_SS13;

import java.util.Scanner;

public class MainMenu {
    private static PatientManager manager = new PatientManager();
    private static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n==== MENU ====");
            System.out.println("1. Them benh nhan");
            System.out.println("2. Xoa benh nhan");
            System.out.println("3. Cap nhat thong tin benh nhan");
            System.out.println("4. Tim kiem benh nhan");
            System.out.println("5. Hien thi danh sach benh nhan");
            System.out.println("6. Ket thuc chuong trinh");
            System.out.print("Lua chon cua ban: ");

            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    System.out.print("Nhập ID (số nguyên): ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Tên: ");
                    String name = sc.nextLine();

                    System.out.print("Tuổi: ");
                    int age = Integer.parseInt(sc.nextLine());

                    System.out.print("Giới tính: ");
                    String gender = sc.nextLine();

                    System.out.print("Bệnh lý: ");
                    String diag = sc.nextLine();

                    Patient p = new Patient(id, name, age, gender, diag);
                    manager.addPatient(p);
                    break;
                case 2:
                    System.out.print("Nhap ID can xoa: ");
                    int idXoa = Integer.parseInt(sc.nextLine());
                    manager.removePatient(idXoa);
                    break;
                case 5:
                    manager.displayPatients();
                    break;
                case 6:
                    System.out.println("Tam biet!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
                    break;
            }
        } while (choice != 6);
    }
}