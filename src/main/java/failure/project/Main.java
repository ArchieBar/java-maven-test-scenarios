package failure.project;

/**
 * Точка входа в демонстрационный проект.
 *
 * <p>Приложение создает экземпляр {@link ResultAnalyzer} и выводит краткий результат,
 * чтобы основной код проекта не ограничивался только тестами.</p>
 */
public class Main {
    /**
     * Запускает демонстрационное приложение.
     *
     * @param args аргументы командной строки, которые не используются в примере
     */
    public static void main(String[] args) {
        ResultAnalyzer analyzer = new ResultAnalyzer("Sample analyzer");
        int sum = analyzer.sum(2, 3);

        System.out.printf(
                "Analyzer '%s' calculated the sum: %d%n",
                analyzer.getName(),
                sum
        );
    }
}
