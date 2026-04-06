package Session15.LT1;

import java.time.LocalDate;

public class Movie {
    private String id;
    private String title;
    private String director;
    private LocalDate releaseDate;
    private double rating;

    public Movie() {}

    public Movie(String id, String title, String director, LocalDate releaseDate, double rating) {
        this.id = id;
        this.title = title;
        this.director = director;
        this.releaseDate = releaseDate;
        this.rating = rating;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public double getRating() {
        return rating;
    }

    public void input(java.util.Scanner sc) {
        System.out.print("Nhập ID: ");
        this.id = sc.nextLine();

        System.out.print("Nhập tên phim: ");
        this.title = sc.nextLine();

        System.out.print("Nhập đạo diễn: ");
        this.director = sc.nextLine();

        while (true) {
            try {
                System.out.print("Nhập ngày phát hành (yyyy-MM-dd): ");
                this.releaseDate = LocalDate.parse(sc.nextLine());
                break;
            } catch (Exception e) {
                System.out.println("Sai định dạng ngày!");
            }
        }

        while (true) {
            try {
                System.out.print("Nhập rating: ");
                this.rating = Double.parseDouble(sc.nextLine());
                break;
            } catch (Exception e) {
                System.out.println("Rating phải là số!");
            }
        }
    }

    public void display() {
        System.out.println("ID: " + id +
                ", Tên: " + title +
                ", Đạo diễn: " + director +
                ", Ngày phát hành: " + releaseDate +
                ", Rating: " + rating);
    }
}
