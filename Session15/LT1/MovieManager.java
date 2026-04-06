package Session15.LT1;


import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class MovieManager implements Manage<Movie> {

    ArrayList<Movie> list = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public void add(Movie item) {
        item.input(sc);
        list.add(item);
        System.out.println("Thêm phim thành công!");
    }

    public void update(String id) {
        boolean found = false;

        for (Movie m : list) {
            if (m.getId().equalsIgnoreCase(id)) {
                System.out.println("Nhập lại thông tin phim:");
                m.input(sc);
                found = true;
                System.out.println("Cập nhật thành công!");
                break;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy phim!");
        }
    }

    public void delete(String id) {
        Iterator<Movie> it = list.iterator();
        boolean found = false;

        while (it.hasNext()) {
            Movie m = it.next();
            if (m.getId().equalsIgnoreCase(id)) {
                it.remove();
                found = true;
                System.out.println("Xóa thành công!");
                break;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy phim!");
        }
    }

    public void display() {
        if (list.isEmpty()) {
            System.out.println("Danh sách trống!");
            return;
        }

        for (Movie m : list) {
            m.display();
        }
    }

    // tìm theo tên
    public void searchByTitle(String title) {
        boolean found = false;

        for (Movie m : list) {
            if (m.getTitle().toLowerCase().contains(title.toLowerCase())) {
                m.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy phim!");
        }
    }

    // lọc rating > 8
    public void filterRating() {
        boolean found = false;

        for (Movie m : list) {
            if (m.getRating() > 8.0) {
                m.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không có phim nào > 8.0");
        }
    }
}
