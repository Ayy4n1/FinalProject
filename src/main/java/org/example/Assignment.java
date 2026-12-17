package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@EqualsAndHashCode
/**
 * Represents an academic assignment with a title, weight, and score.
 */
public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores;

    private static int nextId = 1;

    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("A%02d", nextId++);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();
    }

    public double calcAssignmentAvg() {
        if (scores == null || scores.isEmpty()) {
            return 0.0;
        }

        double sum = 0.0;
        int count = 0;

        for (int i = 0; i < scores.size(); i++) {
            Integer score = scores.get(i);
            if (score != null) {
                sum += score;
                count++;
            }
        }

        if (count == 0) {
            return 0.0;
        }

        return sum / count;
    }

    public void generateRandomScore() {
        if (scores == null) {
            return;
        }

        for (int i = 0; i < scores.size(); i++) {
            int bucket = (int) (Math.random() * 11);

            int score = switch (bucket) {
                case 0 -> (int) (Math.random() * 60);
                case 1, 2 -> 60 + (int) (Math.random() * 10);
                case 3, 4 -> 70 + (int) (Math.random() * 10);
                case 5, 6, 7, 8 -> 80 + (int) (Math.random() * 10);
                default -> 90 + (int) (Math.random() * 11);
            };
            scores.set(i, score);
        }
    }

    @Override
    public String toString() {
        return "Assignment(assignmentId=" + assignmentId
                + ", assignmentName=" + assignmentName
                + ", weight=" + weight + ")";
    }
}