package failure.project;

import org.junit.Assert;
import org.junit.Test;

/**
 * Успешные тесты для {@link ResultAnalyzer}.
 */
public class ResultAnalyzerSuccessTest {

    /**
     * Проверяет, что имя анализатора сохраняется после создания объекта.
     */
    @Test
    public void shouldStoreAnalyzerName() {
        ResultAnalyzer analyzer = new ResultAnalyzer("Success case");

        Assert.assertEquals("Success case", analyzer.getName());
    }

    /**
     * Проверяет, что базовый класс корректно складывает два числа.
     */
    @Test
    public void shouldReturnCorrectSum() {
        ResultAnalyzer analyzer = new ResultAnalyzer("Success case");

        Assert.assertEquals(5, analyzer.sum(2, 3));
    }

    /**
     * Проверяет, что порог успешного результата определяется верно.
     */
    @Test
    public void shouldRecognizeSuccessfulScore() {
        ResultAnalyzer analyzer = new ResultAnalyzer("Success threshold");

        Assert.assertTrue(analyzer.isSuccessfulScore(75));
    }

    /**
     * Проверяет, что значение ниже порога не считается успешным результатом.
     */
    @Test
    public void shouldRejectUnsuccessfulScore() {
        ResultAnalyzer analyzer = new ResultAnalyzer("Failure threshold");

        Assert.assertFalse(analyzer.isSuccessfulScore(59));
    }
}
