# Movie Recommendation Engine

A content-based movie recommendation system implemented in Java. This application analyzes movie features and suggests similar titles using the **Weighted Cosine Similarity** algorithm.

## Features

* **Data Parsing:** Reads movie metadata, feature vectors, and weights from a CSV file.
* **Find by Movie:** Select an existing movie to find the top 3 most similar titles.
* **Find by Preferences:** Manually rate genre importance (0-5) to get personalized recommendations.
* **Unit Testing:** Includes comprehensive tests covering edge cases (orthogonal vectors, identical vectors, weight application).

## Algorithm

The core engine calculates similarity between two vectors ($A$ and $B$) using weighted cosine similarity:

$$\text{Similarity} = \frac{\sum (A_i \cdot W_i) \cdot (B_i \cdot W_i)}{\sqrt{\sum (A_i \cdot W_i)^2} \cdot \sqrt{\sum (B_i \cdot W_i)^2}}$$

Where $W$ represents the weight (importance) of each feature defined in the dataset.

## Getting Started

### Prerequisites
* Java Development Kit (JDK) 8 or higher.
* A `movies.csv` file in the root directory (format: Header -> Weights -> Data).

### Installation & Run

1.  **Compile the project:**
    ```bash
    javac Main.java
    ```

2.  **Run the application:**
    ```bash
    java Main
    ```

## Testing

The project uses **JUnit 5** for unit testing. The `RecommendationEngineTest.java` covers:
* `testIdenticalVectors`: Ensures 100% match for identical inputs.
* `testOrthogonalVectors`: Ensures 0% match for completely different inputs.
* `testWeightedSimilarity`: Verifies that feature weights influence the result correctly.
* `testLengthMismatch`: Checks for error handling (Exceptions).

## Project Structure

* `Main.java` - Main application logic, UI, and algorithm implementation.
* `RecommendationEngineTest.java` - Unit tests.
* `movies.csv` - Dataset containing movie features and weights.

---
*Created as a Computer Science assignment.*
