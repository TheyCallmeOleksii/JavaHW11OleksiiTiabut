import java.util.Iterator;
import java.util.stream.Stream;

public class Task5 {
    public static void main(String[] args) {
        Stream<String> first = Stream.of("A", "B", "C", "D");
        Stream<String> second = Stream.of("1", "2", "3");

        zip(first, second).forEach(System.out::println);
    }

    public static <T> Stream<T> zip(Stream<T> first, Stream<T> second) {
        Iterator<T> iter1 = first.iterator();
        Iterator<T> iter2 = second.iterator();

        Stream.Builder<T> builder = Stream.builder();

        while (iter1.hasNext() && iter2.hasNext()) {
            builder.add(iter1.next());
            builder.add(iter2.next());
        }

        return builder.build();
    }
}