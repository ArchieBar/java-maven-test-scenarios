package failure.project;

/**
 * Небольшой базовый класс для демонстрации разных результатов тестирования.
 *
 * <p>Класс содержит простую бизнес-логику, чтобы было легко увидеть три сценария:
 * успешное выполнение теста, пропуск теста и намеренное падение теста.</p>
 */
public class ResultAnalyzer {

    /**
     * Понятное человеку имя экземпляра анализатора.
     */
    private final String name;

    /**
     * Создает новый анализатор с непустым именем.
     *
     * @param name отображаемое имя анализатора
     * @throws IllegalArgumentException если имя равно {@code null} или пустое
     */
    public ResultAnalyzer(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Analyzer name must not be blank.");
        }
        this.name = name;
    }

    /**
     * Возвращает имя анализатора.
     *
     * @return имя анализатора
     */
    public String getName() {
        return name;
    }

    /**
     * Складывает два целых числа.
     *
     * @param left первое число
     * @param right второе число
     * @return арифметическая сумма двух чисел
     */
    public int sum(int left, int right) {
        return left + right;
    }

    /**
     * Проверяет, считается ли переданное количество баллов успешным.
     *
     * <p>Результат считается успешным, если он больше либо равен {@code 60}.</p>
     *
     * @param score значение для проверки
     * @return {@code true}, если результат успешный, иначе {@code false}
     */
    public boolean isSuccessfulScore(int score) {
        return score >= 60;
    }
}
