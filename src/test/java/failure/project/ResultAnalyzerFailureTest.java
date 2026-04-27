package failure.project;

import org.junit.Assert;
import org.junit.Test;

/**
 * Падающие тесты для {@link ResultAnalyzer}.
 *
 * <p>Проверка в этом классе намеренно некорректна, чтобы продемонстрировать падение
 * сборки из-за ошибочного теста.</p>
 */
public class ResultAnalyzerFailureTest {

    /**
     * Демонстрирует намеренно падающий тест с неверным ожидаемым значением.
     */
    @Test
    public void shouldFailIntentionally() {
        ResultAnalyzer analyzer = new ResultAnalyzer("Failure case");

        Assert.assertEquals("This failure is intentional for demonstration.", 10, analyzer.sum(2, 3));
    }

    /**
     * Демонстрирует второй намеренно падающий тест с неверным ожидаемым именем.
     */
    @Test
    public void shouldFailOnWrongAnalyzerName() {
        ResultAnalyzer analyzer = new ResultAnalyzer("Failure case");

        Assert.assertEquals("This failure is intentional for demonstration.", "Unexpected name", analyzer.getName());
    }

    /**
     * Демонстрирует третий намеренно падающий тест с неверным ожиданием по порогу.
     */
    @Test
    public void shouldFailOnWrongScoreExpectation() {
        ResultAnalyzer analyzer = new ResultAnalyzer("Failure threshold");

        Assert.assertFalse("This failure is intentional for demonstration.", analyzer.isSuccessfulScore(75));
    }
}
