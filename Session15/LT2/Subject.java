package Session15.LT2;

import java.time.LocalDate;

public class Subject {
    private String code;
    private String name;
    private int credits;
    private LocalDate startDate;

    public Subject() {}

    public Subject(String code, String name, int credits, LocalDate startDate) {
        this.code = code;
        this.name = name;
        this.credits = credits;
        this.startDate = startDate;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getCredits() {
        return credits;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setCredits(int credits) throws IllegalArgumentException {
        if (credits <= 0 || credits > 10) {
            throw new IllegalArgumentException("Tín chỉ phải từ 1 đến 10!");
        }
        this.credits = credits;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    @Override
    public String toString() {
        return "Code: " + code +
                ", Name: " + name +
                ", Credits: " + credits +
                ", StartDate: " + startDate;
    }
}
