package Session15.LT1;

public interface Manage<T> {
    void add(T item);
    void update(String id);
    void delete(String id);
    void display();
}
