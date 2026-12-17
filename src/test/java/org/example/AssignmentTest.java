package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AssignmentTest {

    @Test
    @DisplayName("Assignment constructor: sets fields, ID format, and empty scores list")
    void testConstructor() {
        Assignment assignment = new Assignment("Midterm Exam", 30.0);

        assertNotNull(assignment.getAssignmentId());
        assertTrue(assignment.getAssignmentId().startsWith("A"));
        assertEquals("Midterm Exam", assignment.getAssignmentName());
        assertEquals(30.0, assignment.getWeight());
        assertNotNull(assignment.getScores());
        assertEquals(0, assignment.getScores().size());
    }

    @Test
    @DisplayName("calcAssignmentAvg: calculates average ignoring null scores")
    void testCalcAssignmentAvg_withScoresAndNulls() {
        Assignment assignment = new Assignment("Lab 1", 20.0);
        assignment.setScores(Arrays.asList(80, null, 90, 100));

        double expResult = 90.0;
        double result = assignment.calcAssignmentAvg();

        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("calcAssignmentAvg: empty scores returns 0.0")
    void testCalcAssignmentAvg_emptyScores() {
        Assignment assignment = new Assignment("Quiz 1", 10.0);

        double expResult = 0.0;
        double result = assignment.calcAssignmentAvg();

        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("calcAssignmentAvg: all null scores returns 0.0")
    void testCalcAssignmentAvg_allNullScores() {
        Assignment assignment = new Assignment("Project", 40.0);
        assignment.setScores(Arrays.asList(null, null));

        double expResult = 0.0;
        double result = assignment.calcAssignmentAvg();

        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("generateRandomScore: populates all slots with scores in [0, 100]")
    void testGenerateRandomScore_rangeCheck() {
        Assignment assignment = new Assignment("Final Exam", 40.0);
        List<Integer> initialScores = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            initialScores.add(null);
        }
        assignment.setScores(initialScores);

        assignment.generateRandomScore();

        assertEquals(20, assignment.getScores().size());
        for (int i = 0; i < assignment.getScores().size(); i++) {
            Integer score = assignment.getScores().get(i);
            assertNotNull(score);
            assertTrue(score >= 0 && score <= 100);
        }
    }

    @Test
    @DisplayName("toString: includes assignmentId, assignmentName, and weight")
    void testToString() {
        Assignment assignment = new Assignment("Homework 1", 15.0);
        String result = assignment.toString();

        assertTrue(result.contains(assignment.getAssignmentId()));
        assertTrue(result.contains("Homework 1"));
        assertTrue(result.contains("15.0"));
    }
}