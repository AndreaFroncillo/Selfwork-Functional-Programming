import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class App {

    public static void main(String[] args) {

        List<Apple> apples = List.of(
                new Apple(Color.GREEN, 120),
                new Apple(Color.RED, 170),
                new Apple(Color.GREEN, 150),
                new Apple(Color.RED, 110),
                new Apple(Color.GREEN, 89),
                new Apple(Color.RED, 75),
                new Apple(Color.GREEN, 180),
                new Apple(Color.RED, 115)
        );

        List<Apple> redApples = filterApples(
                apples,
                apple -> apple.getColor().equals(Color.RED)
        );

        List<Apple> greenApples = filterApples(
                apples,
                apple -> apple.getColor().equals(Color.GREEN)
        );

        List<Apple> heavyApples = filterApples(
                apples,
                apple -> apple.getWeight() > 150
        );

        List<Apple> redHeavyApples = filterApples(
                apples,
                apple -> apple.getColor().equals(Color.RED)
                        && apple.getWeight() > 150
        );

        System.out.println("Mele rosse:");
        redApples.forEach(System.out::println);

        System.out.println("\nMele verdi:");
        greenApples.forEach(System.out::println);

        System.out.println("\nMele pesanti:");
        heavyApples.forEach(System.out::println);

        System.out.println("\nMele rosse e pesanti:");
        redHeavyApples.forEach(System.out::println);
    }

    public static List<Apple> filterApples(
            List<Apple> apples,
            Predicate<Apple> predicate
    ) {
        List<Apple> result = new ArrayList<>();

        for (Apple apple : apples) {
            if (predicate.test(apple)) {
                result.add(apple);
            }
        }

        return result;
    }
}