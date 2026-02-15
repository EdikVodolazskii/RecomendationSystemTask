import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import java.util.Map;

/**
 * Movie Recommendation Engine Application.
 *
 * <p>This program implements a content-based recommendation system.
 * It reads movie metadata (features and weights) from a 'movies.csv' file
 * and calculates recommendations using the Weighted Cosine Similarity algorithm.</p>
 *
 * <p>Key functionalities:</p>
 * <ul>
 * <li>Data loading from CSV (Parsing headers, weights, and movie vectors).</li>
 * <li>Interactive Command Line Interface (CLI) for user interaction.</li>
 * <li>Recommendation based on an existing movie selection.</li>
 * <li>Recommendation based on manual user feature preferences.</li>
 * </ul>
 */
public class Main
{
    /**
     * The main entry point of the application.
     *
     * <p>Handles the following workflow:</p>
     * <ol>
     * <li>Reads "movies.csv" to initialize headers, weights, and the movie database.</li>
     * <li>Provides a menu loop for user interaction.</li>
     * <li>Captures user input and invokes the recommendation engine.</li>
     * </ol>
     *
     * @param args Command line arguments (not used in this application).
     */
    public static void main(String[] args)
    {
        List<String> headers = new ArrayList<>();
        List<Double> weights = new ArrayList<>();
        HashMap<String, List<Double>> films = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader("movies.csv"));){

            String head = br.readLine();
            headers = List.of(head.split(","));

            String weightsStr = br.readLine();
            String[] wParts = weightsStr.split(",");
            for (int i = 1; i < wParts.length; i++) {
                weights.add(Double.parseDouble(wParts[i]));
            }

            String currentFilm;
            while((currentFilm = br.readLine()) != null)
            {
                String[] film = currentFilm.split(",");
                List<Double> marks = new ArrayList<>();
                for(int i = 1; i<film.length; i++) {
                    marks.add(Double.parseDouble(film[i]));
                }
                films.put(film[0], marks);
            }

        } catch (IOException e) {
            System.out.println("File read exception: " + e.getMessage());
        }

        if (films.isEmpty()) return;

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Find by movie");
            System.out.println("2. Find by preferences");
            System.out.println("3. Exit");

            int choice = scanner.nextInt();

            if (choice == 3) {
                break;
            }

            if (choice == 1) {
                List<String> movieNames = new ArrayList<>(films.keySet());
                for (int i = 0; i < movieNames.size(); i++) {
                    System.out.println((i + 1) + ". " + movieNames.get(i));
                }

                int index = scanner.nextInt() - 1;
                if (index >= 0 && index < movieNames.size()) {
                    String chosenName = movieNames.get(index);
                    System.out.println(getRecommendations(films, films.get(chosenName), weights));
                }
            } else if (choice == 2) {
                List<Double> userPreferences = new ArrayList<>();
                for (int i = 1; i < headers.size(); i++) {
                    System.out.println("Rate " + headers.get(i) + " (0-5):");
                    userPreferences.add(scanner.nextDouble());
                }
                System.out.println(getRecommendations(films, userPreferences, weights));
            }
        }
    }

    /**
     * Calculates the Weighted Cosine Similarity between two feature vectors.
     *
     * <p>The method computes the dot product and the norms of two vectors,
     * applying the specified weights to each feature dimension. This determines
     * how similar two movies (or a movie and a preference set) are.</p>
     *
     * @param v1      The first feature vector (e.g., the target movie or user preferences).
     * @param v2      The second feature vector (e.g., a candidate movie from the database).
     * @param weights The list of weights representing the importance of each feature.
     * @return A double value representing the similarity score (typically between 0.0 and 1.0).
     * @throws IllegalArgumentException If the vectors have different lengths, are empty,
     * or if one of the calculated norms is zero.
     */
    public static double calculateSimilarity(List<Double> v1, List<Double> v2, List<Double> weights) throws IllegalArgumentException
    {
        if (v1.size() != v2.size() || v1.size() != weights.size()) {
            throw new IllegalArgumentException("Vectors lengths aren't same");
        }

        if (v1.isEmpty()) {
            throw new IllegalArgumentException("Vectors can't be empty");
        }

        double dotProduct = 0.0;
        double normA = 0.0;
        double normB = 0.0;

        for(int i = 0; i<v1.size(); i++)
        {
            double weight = weights.get(i);
            double val1 = v1.get(i) * weight;
            double val2 = v2.get(i) * weight;

            dotProduct += val1 * val2;
            normA += Math.pow(val1, 2);
            normB += Math.pow(val2, 2);
        }

        if (normA == 0.0 || normB == 0.0) {
            throw new IllegalArgumentException("One of the numbers is zero");
        }

        return dotProduct / (Math.sqrt(normA) * Math.sqrt(normB));
    }

    /**
     * Generates a list of the top 3 recommended movies based on the target vector.
     *
     * <p>This method performs the following steps:</p>
     * <ol>
     * <li>Iterates through all movies in the database.</li>
     * <li>Calculates the similarity score between the target vector and each movie.</li>
     * <li>Sorts the results in descending order of similarity.</li>
     * <li>Extracts the names of the top 3 matches.</li>
     * </ol>
     *
     * @param films        A HashMap containing movie names as keys and feature vectors as values.
     * @param targetVector The vector representing the user's input (selected movie or manual preferences).
     * @param weights      The weights to be applied during similarity calculation.
     * @return A List of Strings containing the names of the top 3 recommended movies.
     */
    public static List<String> getRecommendations(HashMap<String, List<Double>> films,
                                                  List<Double> targetVector,
                                                  List<Double> weights)
    {
        List<MovieScore> scoreArray = new ArrayList<>();

        for(String filmName: films.keySet())
        {
            scoreArray.add(new MovieScore(filmName, calculateSimilarity(targetVector, films.get(filmName), weights)));
        }

        scoreArray.sort((a, b) -> Double.compare(b.score, a.score));
        List<String> topArr = new ArrayList<>();

        if (scoreArray.size() > 0) topArr.add(scoreArray.get(0).name);
        if (scoreArray.size() > 1) topArr.add(scoreArray.get(1).name);
        if (scoreArray.size() > 2) topArr.add(scoreArray.get(2).name);

        return topArr;
    }

}