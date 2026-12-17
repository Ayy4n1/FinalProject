package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.example.util.Util;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@EqualsAndHashCode
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;

    private static int nextId = 1;

    public Course(String courseName, double credits, Department department) {
        String deptId = (department != null) ? department.getDepartmentId() : null;
        this.courseId = String.format("C-%s-%02d", deptId, nextId++);
        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
    }

    public boolean isAssignmentWeightValid() {
        double totalWeight = 0.0;
        for (int i = 0; i < assignments.size(); i++) {
            totalWeight += assignments.get(i).getWeight();
        }
        return Math.abs(totalWeight - 100.0) < 0.0001;
    }

    public boolean registerStudent(Student student) {
        if (student == null || registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);
        for (int i = 0; i < assignments.size(); i++) {
            assignments.get(i).getScores().add(null);
        }
        return true;
    }

    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);
        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }
        assignments.add(assignment);
        return true;
    }

    public void generateScores() {
        for (int i = 0; i < assignments.size(); i++) {
            assignments.get(i).generateRandomScore();
        }
    }

    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];

        for (int s = 0; s < registeredStudents.size(); s++) {
            double weightedSum = 0.0;
            for (int a = 0; a < assignments.size(); a++) {
                List<Integer> scores = assignments.get(a).getScores();
                if (s < scores.size() && scores.get(s) != null) {
                    weightedSum += scores.get(s) * (assignments.get(a).getWeight() / 100.0);
                }
            }
            averages[s] = (int) Math.round(weightedSum);
        }

        return averages;
    }

    public void displayScores() {
        String deptId = (department != null) ? department.getDepartmentId() : null;
        System.out.println("Course: " + courseName + "(" + courseId + ")");

        System.out.printf("%-24s", "");
        for (int a = 0; a < assignments.size(); a++) {
            System.out.printf("%15s", assignments.get(a).getAssignmentName());
        }
        System.out.printf("%15s%n", "Final Score");

        int[] studentAvgs = calcStudentsAverage();
        for (int s = 0; s < registeredStudents.size(); s++) {
            System.out.printf("%-24s", registeredStudents.get(s).getStudentName());
            for (int a = 0; a < assignments.size(); a++) {
                List<Integer> scores = assignments.get(a).getScores();
                if (s < scores.size() && scores.get(s) != null) {
                    System.out.printf("%15d", scores.get(s));
                } else {
                    System.out.printf("%15s", "N/A");
                }
            }
            System.out.printf("%15d%n", studentAvgs[s]);
        }

        System.out.printf("%-24s", "Average");
        for (int a = 0; a < assignments.size(); a++) {
            int avg = (int) Math.round(assignments.get(a).calcAssignmentAvg());
            System.out.printf("%15d", avg);
        }
        System.out.println();
    }

    public String toSimplifiedString() {
        String deptName = (department != null) ? department.getDepartmentName() : null;
        return "Course(courseId=" + courseId
                + ", courseName=" + courseName
                + ", credits=" + credits
                + ", departmentName=" + deptName + ")";
    }

    @Override
    public String toString() {
        String deptName = (department != null) ? department.getDepartmentName() : null;
        String studentsInfo = "[";
        for (int i = 0; i < registeredStudents.size(); i++) {
            studentsInfo += registeredStudents.get(i).toSimplifiedString();
            if (i < registeredStudents.size() - 1) {
                studentsInfo += ", ";
            }
        }
        studentsInfo += "]";

        return "Course(courseId=" + courseId
                + ", courseName=" + courseName
                + ", credits=" + credits
                + ", departmentName=" + deptName
                + ", assignments=" + assignments
                + ", registeredStudents=" + studentsInfo
                + ", weightValid=" + isAssignmentWeightValid() + ")";
    }
}