package failure.project;

import org.junit.Assume;
import org.junit.Test;

/**
 * Пропускаемые тесты для {@link ResultAnalyzer}.
 *
 * <p>Тест намеренно пропускается через ложное предположение, чтобы в отчете Maven
 * появился сценарий skipped.</p>
 */
public class ResultAnalyzerSkippedTest {

    /**
     * Демонстрирует намеренный пропуск теста.
     */
    @Test
    public void shouldBeSkippedIntentionally() {
        Assume.assumeTrue("Intentional skip for demo purposes.", false);

        ResultAnalyzer analyzer = new ResultAnalyzer("Skipped case");
        analyzer.sum(10, 20);
    }

    /**
     * Демонстрирует второй намеренный пропуск теста.
     */
    @Test
    public void shouldSkipNameValidationIntentionally() {
        Assume.assumeTrue("Intentional skip for demo purposes.", false);

        ResultAnalyzer analyzer = new ResultAnalyzer("Skipped name case");
        analyzer.getName();
    }

    /**
     * Демонстрирует третий намеренный пропуск теста.
     */
    @Test
    public void shouldSkipScoreValidationIntentionally() {
        Assume.assumeTrue("Intentional skip for demo purposes.", false);

        ResultAnalyzer analyzer = new ResultAnalyzer("Skipped score case");
        analyzer.isSuccessfulScore(100);
    }
}
