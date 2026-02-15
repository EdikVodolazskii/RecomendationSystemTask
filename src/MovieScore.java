/**
 * A helper class to store a movie name and its corresponding similarity score.
 * Used for sorting recommendations.
 */

public class MovieScore {

    String name;
    double score;

    public MovieScore(String name, double score)
    {
        this.name = name;
        this.score = score;
    }

}
