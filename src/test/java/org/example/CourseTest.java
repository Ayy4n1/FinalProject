package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CourseTest {

    @Test
    @DisplayName("Course constructor: formats courseId, title case name, and initializes lists")
    void testConstructor() {
        Department dept = new Department("computer science");
        Course course = new Course("object oriented programming", 3.0, dept);

        assertNotNull(course.getCourseId());
        assertTrue(course.getCourseId().startsWith("C-" + dept.getDepartmentId() + "-"));
        assertEquals("Object Oriented Programming", course.getCourseName());
        assertEquals(3.0, course.getCredits());
        assertEquals(dept, course.getDepartment());
        assertNotNull(course.getAssignments());
        assertEquals(0, course.getAssignments().size());
        assertNotNull(course.getRegisteredStudents());
        assertEquals(0, course.getRegisteredStudents().size());
    }

    @Test
    @DisplayName("isAssignmentWeightValid: true when weights sum to 100")
    void testIsAssignmentWeightValid_validWeights() {
        Department dept = new Department("Mathematics");
        Course course = new Course("Linear Algebra", 3.0, dept);
        course.addAssignment("Homework", 40.0);
        course.addAssignment("Exam", 60.0);

        boolean expResult = true;
        boolean result = course.isAssignmentWeightValid();

        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("isAssignmentWeightValid: false when weights do not sum to 100")
    void testIsAssignmentWeightValid_invalidWeights() {
        Department dept = new Department("Physics");
        Course course = new Course("Optics", 3.0, dept);
        course.addAssignment("Lab", 30.0);
        course.addAssignment("Test", 50.0);

        boolean expResult = false;
        boolean result = course.isAssignmentWeightValid();

        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("registerStudent: adds student and null score slots to existing assignments")
    void testRegisterStudent_newStudent() {
        Department dept = new Department("Computer Science");
        Course course = new Course("Data Structures", 4.0, dept);
        course.addAssignment("Quiz 1", 50.0);
        course.addAssignment("Final", 50.0);

        Address addr = new Address(10, "Main St", "Montreal", Address.Province.QC, "H3Z2Y7");
        Student student = new Student("alice smith", Student.Gender.FEMALE, addr, dept);

        boolean expResult = true;
        boolean result = course.registerStudent(student);

        assertEquals(expResult, result);
        assertEquals(1, course.getRegisteredStudents().size());
        assertEquals(student, course.getRegisteredStudents().get(0));
        assertNull(course.getAssignments().get(0).getScores().get(0));
        assertNull(course.getAssignments().get(1).getScores().get(0));
    }

    @Test
    @DisplayName("addAssignment: adds assignment and null score slot for registered students")
    void testAddAssignment_withRegisteredStudent() {
        Department dept = new Department("Biology");
        Course course = new Course("Ecology", 3.0, dept);
        Address addr = new Address(22, "Oak Ave", "Laval", Address.Province.QC, "H7N1A1");
        Student student = new Student("bob lee", Student.Gender.MALE, addr, dept);

        course.registerStudent(student);
        boolean expResult = true;
        boolean result = course.addAssignment("Field Report", 100.0);

        assertEquals(expResult, result);
        assertEquals(1, course.getAssignments().size());
        assertEquals(1, course.getAssignments().get(0).getScores().size());
        assertNull(course.getAssignments().get(0).getScores().get(0));
    }

    @Test
    @DisplayName("generateScores and calcStudentsAverage: populates scores and computes weighted average")
    void testGenerateScoresAndCalcStudentsAverage() {
        Department dept = new Department("Computer Science");
        Course course = new Course("Algorithms", 3.0, dept);
        Address addr = new Address(50, "King St", "Montreal", Address.Province.QC, "H3B1A1");
        Student student = new Student("charlie kim", Student.Gender.MALE, addr, dept);

        course.registerStudent(student);
        course.addAssignment("Part 1", 40.0);
        course.addAssignment("Part 2", 60.0);

        course.generateScores();
        int[] averages = course.calcStudentsAverage();

        assertEquals(1, averages.length);
        assertTrue(averages[0] >= 0 && averages[0] <= 100);
    }

    @Test
    @DisplayName("calcStudentsAverage: exact known scores produce expected weighted average")
    void testCalcStudentsAverage_exactCalculation() {
        Department dept = new Department("History");
        Course course = new Course("Modern History", 3.0, dept);
        Address addr = new Address(77, "Queen St", "Montreal", Address.Province.QC, "H2X1Y4");
        Student student = new Student("diana prince", Student.Gender.FEMALE, addr, dept);

        course.registerStudent(student);
        course.addAssignment("Essay", 50.0);
        course.addAssignment("Exam", 50.0);

        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 100);

        int[] expResult = {90};
        int[] result = course.calcStudentsAverage();

        assertArrayEquals(expResult, result);
    }

    @Test
    @DisplayName("toSimplifiedString: includes courseId, courseName, credits, and departmentName")
    void testToSimplifiedString() {
        Department dept = new Department("Chemistry");
        Course course = new Course("Organic Chemistry", 4.0, dept);

        String result = course.toSimplifiedString();
        assertTrue(result.contains(course.getCourseId()));
        assertTrue(result.contains("Organic Chemistry"));
        assertTrue(result.contains("4.0"));
        assertTrue(result.contains("Chemistry"));
    }
}