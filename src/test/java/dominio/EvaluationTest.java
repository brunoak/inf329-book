package dominio;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Unit tests for the {@link dominio.Evaluation} class.
 * <p>
 * Verifies the correct creation of evaluation objects and ensures that
 * invalid ratings (negative or above 5) are properly rejected by the system.
 *
 * @author Leonardo Henrique
 */
public class EvaluationTest {
    /**
     * Verifies that an Evaluation object is correctly created when valid data is provided.
     * Checks if the customer ID, book ID, and rating stored match the input values.
     */
    @Test
    public void testEvaluationCreation() {
        int customerId = 1;
        int bookId = 101;
        int rating = 4;

        Evaluation evaluation = new Evaluation(customerId, bookId, rating);

        assertEquals(customerId, evaluation.getCustomerId());
        assertEquals(bookId, evaluation.getBookId());
        assertEquals(rating, evaluation.getRating());
    }
    /**
     * Verifies that creating an Evaluation with a negative rating throws an exception.
     * The system expects ratings between 0 and 5.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testInvalidRatingNegative() {
        new Evaluation(1, 101, -1);
    }

    /**
     * Verifies that creating an Evaluation with a rating higher than the limit (5) throws an exception.
     * This ensures data integrity for the recommendation algorithm.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testInvalidRatingOverLimit() {
        new Evaluation(1, 101, 6);
    }
}
