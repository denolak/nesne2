import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public class Repository<T> {

    private List<T> items = new ArrayList<>();

    public void add(T item) {
        items.add(item);
    }

    public List<T> getAll() {
        return items;
    }

    // Generic method + lambda kullanımı
    public Optional<T> findFirst(Predicate<T> condition) {
        return items.stream().filter(condition).findFirst();
    }

    public void removeIf(Predicate<T> condition) {
        items.removeIf(condition);
    }
}