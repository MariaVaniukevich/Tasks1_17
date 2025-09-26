package task_17;

// Необходимо сформировать список цветов кислых фломастеров и вывести его
// в формате ["цвет1", ..., "цветN"] пример ["красный", "зелёный", "жёлтый"]

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Flomaster {
    final String color;
    final String taste;

    public Flomaster(String c, String t) {
        color = c;
        taste = t;
    }

    public String getTaste() {
        return taste;
    }
    public String getColor() {
        return color;
    }

    public static void main(String[] args) {
        Set<Flomaster> flomasterSet = Set.of(
                new Flomaster("красный", "кислый"),
                new Flomaster("зелёный", "кислый"),
                new Flomaster("жёлтый", "кислый"),
                new Flomaster("синий", "сладкий")
        );

        String result = getSourFlomaster(flomasterSet);
        System.out.println(result);
    }
    //РЕАЛИЗОВАТЬ МЕТОД
    public static String getSourFlomaster(Set<Flomaster> flomasterSet) {
        List<String> sourColors = flomasterSet.stream()
                .filter(f -> f.getTaste().equals("кислый"))
                .map(Flomaster::getColor)
                .collect(Collectors.toList());

        return sourColors.toString();
    }
}