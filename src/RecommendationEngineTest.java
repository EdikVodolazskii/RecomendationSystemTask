import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import java.util.Arrays;

/**
 * Unit tests for the Recommendation Engine logic.
 *
 * <p>This class uses JUnit 5 to verify the correctness of the
 * {@code Main.calculateSimilarity} method. It covers various scenarios
 * including perfect matches, no similarity, weighted calculations, and
 * error handling for invalid inputs.</p>
 */
public class RecommendationEngineTest {

    /**
     * Verifies the algorithm's behavior with identical vectors.
     *
     * <p><strong>Scenario:</strong> Comparing a movie to itself or another movie with
     * exactly the same features.</p>
     * <p><strong>Expected Result:</strong> The similarity score must be 1.0 (100% match),
     * as the angle between identical vectors is 0 degrees.</p>
     */
    @Test
    void testIdenticalVectors() {
        List<Double> v1 = Arrays.asList(1.0, 2.0, 3.0);
        List<Double> v2 = Arrays.asList(1.0, 2.0, 3.0);
        List<Double> weights = Arrays.asList(1.0, 1.0, 1.0);

        double result = Main.calculateSimilarity(v1, v2, weights);

        assertEquals(1.0, result, 0.0001, "Identical vectors should return 1.0");
    }

    /**
     * Verifies the algorithm's behavior with orthogonal (perpendicular) vectors.
     *
     * <p><strong>Scenario:</strong> Comparing two movies that share absolutely no common features
     * (e.g., one has value 1.0 where the other has 0.0).</p>
     * <p><strong>Expected Result:</strong> The similarity score must be 0.0, indicating
     * complete dissimilarity.</p>
     */
    @Test
    void testOrthogonalVectors() {
        List<Double> v1 = Arrays.asList(1.0, 0.0);
        List<Double> v2 = Arrays.asList(0.0, 1.0);
        List<Double> weights = Arrays.asList(1.0, 1.0);

        double result = Main.calculateSimilarity(v1, v2, weights);

        assertEquals(0.0, result, 0.0001, "Orthogonal vectors should return 0.0");
    }

    /**
     * Verifies the correct application of weights in the similarity calculation.
     *
     * <p><strong>Scenario:</strong> Calculates similarity where specific features are weighted differently.
     * This ensures that the 'weights' array correctly influences the dot product and norms.</p>
     * <p><strong>Expected Result:</strong> Based on the input vectors {1.0, 1.0} and {1.0, 0.0}
     * with weights {0.5, 0.5}, the result should be approximately 0.7071.</p>
     */
    @Test
    void testWeightedSimilarity() {
        List<Double> v1 = Arrays.asList(1.0, 1.0);
        List<Double> v2 = Arrays.asList(1.0, 0.0);
        List<Double> weights = Arrays.asList(0.5, 0.5);

        double result = Main.calculateSimilarity(v1, v2, weights);

        assertEquals(0.7071, result, 0.01, "Weighted calculation result should match expected math");
    }

    /**
     * Verifies error handling for vectors of mismatched lengths.
     *
     * <p><strong>Scenario:</strong> Attempting to compare a vector of size 3 with a vector of size 2.</p>
     * <p><strong>Expected Result:</strong> The method should throw an {@code IllegalArgumentException}
     * to prevent invalid mathematical operations.</p>
     */
    @Test
    void testLengthMismatch() {
        List<Double> v1 = Arrays.asList(1.0, 2.0, 3.0);
        List<Double> v2 = Arrays.asList(1.0, 2.0);
        List<Double> weights = Arrays.asList(1.0, 1.0, 1.0);

        assertThrows(IllegalArgumentException.class, () -> {
            Main.calculateSimilarity(v1, v2, weights);
        }, "Should throw exception when vector lengths differ");
    }
}