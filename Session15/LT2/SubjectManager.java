package Session15.LT2;

import java.util.ArrayList;
import java.util.Optional;

public class SubjectManager implements Manage<Subject> {

    ArrayList<Subject> list = new ArrayList<>();

    public void add(Subject item) {
        list.add(item);
        System.out.println("Thêm môn học thành công!");
    }

    public void delete(String code) {
        boolean removed = list.removeIf(s -> s.getCode().equalsIgnoreCase(code));

        if (removed) {
            System.out.println("Xóa thành công!");
        } else {
            System.out.println("Không tìm thấy môn học!");
        }
    }

    public void display() {
        if (list.isEmpty()) {
            System.out.println("Danh sách trống!");
            return;
        }

        list.forEach(System.out::println);
    }

    // tìm kiếm bằng Stream + Optional
    public void searchByName(String name) {
        Optional<Subject> result = list.stream()
                .filter(s -> s.getName().toLowerCase().contains(name.toLowerCase()))
                .findFirst();

        if (result.isPresent()) {
            System.out.println(result.get());
        } else {
            System.out.println("Không có môn học phù hợp");
        }
    }

    // lọc credits > 3
    public void filterCredits() {
        list.stream()
                .filter(s -> s.getCredits() > 3)
                .forEach(System.out::println);
    }
}
