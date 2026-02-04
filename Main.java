/*
Create three versions of a method called calculateClassAverage
version1 takes 2 double scores as parameters
version2 takes 3 double scores
version3 takes an array of double scores
each method must return the calculated average as a double 

Goal: demonstrate how the same method name can handle different amounts of data
*/

public class Main{

    // version 1
    public static double calculateClassAverage(double score1, double score2) {
        return (score1 + score2) / 2;
    }

    // version 2
    public static double calculateClassAverage(double score1, double score2, double score3) {
        return (score1 + score2 + score3) / 3;
    }

    // version 3
    public static double calculateClassAverage(double[] scores) {
        if (scores.length == 0) {
            return 0.0;
        }

        double sum = 0;

        for (double score : scores) {
            sum += score;
        }

        return sum / scores.length;
    }

    public static void main(String[] args) {
        // Testing version 1
        double avg1 = calculateClassAverage(85.5, 90.0);
        System.out.println("Average of 2 scores: " + avg1);

        // Testing version 2
        double avg2 = calculateClassAverage(85.5, 90.0, 78.0);
        System.out.println("Average of 3 scores: " + avg2);

        // Testing version 3
        double[] scoresArray = {85.5, 90.0, 78.0, 92.0};
        double avg3 = calculateClassAverage(scoresArray);
        System.out.println("Average of array of scores: " + avg3);
    }
}
