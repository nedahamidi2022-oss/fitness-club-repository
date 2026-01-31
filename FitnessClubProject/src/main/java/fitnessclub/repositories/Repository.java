package fitnessclub.repositories;

public interface Repository<T> {

    void add(T item);
    void remove(T item);
    T findById(int id);
}
