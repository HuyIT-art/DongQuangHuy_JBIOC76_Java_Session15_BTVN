package Session15.LT2;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SubjectManager manager = new SubjectManager();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        int choice;

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Hiển thị danh sách");
            System.out.println("2. Thêm môn học");
            System.out.println("3. Xóa môn học");
            System.out.println("4. Tìm theo tên");
            System.out.println("5. Lọc credits > 3");
            System.out.println("6. Thoát");
            System.out.print("Chọn: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Nhập số hợp lệ!");
                continue;
            }

            switch (choice) {
                case 1:
                    manager.display();
                    break;

                case 2:
                    Subject s = new Subject();

                    System.out.print("Nhập code: ");
                    s.setCode(sc.nextLine());

                    System.out.print("Nhập name: ");
                    s.setName(sc.nextLine());

                    // nhập credits
                    while (true) {
                        try {
                            System.out.print("Nhập credits: ");
                            int credits = Integer.parseInt(sc.nextLine());
                            s.setCredits(credits);
                            break;
                        } catch (Exception e) {
                            System.out.println("Tín chỉ không hợp lệ!");
                        }
                    }

                    // nhập ngày
                    while (true) {
                        try {
                            System.out.print("Nhập ngày (yyyy-MM-dd): ");
                            s.setStartDate(LocalDate.parse(sc.nextLine(), formatter));
                            break;
                        } catch (Exception e) {
                            System.out.println("Sai định dạng ngày!");
                        }
                    }

                    manager.add(s);
                    break;

                case 3:
                    System.out.print("Nhập code cần xóa: ");
                    manager.delete(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Nhập tên cần tìm: ");
                    manager.searchByName(sc.nextLine());
                    break;

                case 5:
                    manager.filterCredits();
                    break;

                case 6:
                    System.out.println("Thoát...");
                    return;

                default:
                    System.out.println("Chọn sai!");
            }
        }
    }
}
