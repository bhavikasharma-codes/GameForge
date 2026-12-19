import java.util.ArrayList;
import java.util.List;

/** Reusable generic container: can hold Question, ScoreRecord, String, etc. */
public class GameDataManager<T> {
    private final List<T> items = new ArrayList<T>();

    public void add(T item) { items.add(item); }
    public List<T> getItems() { return new ArrayList<T>(items); }

    public static <T> void printItems(List<T> values) {
        for (T value : values) System.out.println(value);
    }

    /** Bounded type parameter: T must implement Comparable<T>. */
    public static <T extends Comparable<T>> T maximum(T first, T second) {
        return first.compareTo(second) >= 0 ? first : second;
    }

    /** Unbounded wildcard: accepts a list of any element type. */
    public static void printUnknownList(List<?> values) {
        for (Object value : values) System.out.println(value);
    }

    /** Upper-bounded wildcard: accepts Number and its subclasses. */
    public static double sumNumbers(List<? extends Number> values) {
        double sum = 0;
        for (Number value : values) sum += value.doubleValue();
        return sum;
    }
}
