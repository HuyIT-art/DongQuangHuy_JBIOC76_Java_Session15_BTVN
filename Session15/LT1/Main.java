package Session15.LT1;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MovieManager manager = new MovieManager();

        int choice;

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm phim");
            System.out.println("2. Sửa phim");
            System.out.println("3. Xóa phim");
            System.out.println("4. Hiển thị");
            System.out.println("5. Tìm theo tên");
            System.out.println("6. Lọc rating > 8");
            System.out.println("7. Thoát");
            System.out.print("Chọn: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Nhập số hợp lệ!");
                continue;
            }

            switch (choice) {
                case 1:
                    manager.add(new Movie());
                    break;
                case 2:
                    System.out.print("Nhập id cần sửa: ");
                    manager.update(sc.nextLine());
                    break;
                case 3:
                    System.out.print("Nhập id cần xóa: ");
                    manager.delete(sc.nextLine());
                    break;
                case 4:
                    manager.display();
                    break;
                case 5:
                    System.out.print("Nhập tên cần tìm: ");
                    manager.searchByTitle(sc.nextLine());
                    break;
                case 6:
                    manager.filterRating();
                    break;
                case 7:
                    System.out.println("Thoát...");
                    return;
                default:
                    System.out.println("Chọn sai!");
            }
        }
    }
}
