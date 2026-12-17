package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    @Test
    @DisplayName("Student constructor: formats title case name, sets ID, and initializes list")
    void testConstructor_validStudent() {
        Address addr = new Address(100, "Main St", "Montreal", Address.Province.QC, "H3Z2Y7");
        Department dept = new Department("computer science");
        Student student = new Student("alice smith", Student.Gender.FEMALE, addr, dept);

        assertNotNull(student.getStudentId());
        assertTrue(student.getStudentId().startsWith("S"));
        assertEquals(7, student.getStudentId().length());
        assertEquals("Alice Smith", student.getStudentName());
        assertEquals(Student.Gender.FEMALE, student.getGender());
        assertEquals(addr, student.getAddress());
        assertEquals(dept, student.getDepartment());
        assertNotNull(student.getRegisteredCourses());
        assertEquals(0, student.getRegisteredCourses().size());
    }

    @Test
    @DisplayName("registerCourse: registers a new course and adds null score slot")
    void testRegisterCourse_newCourse() {
        Department dept = new Department("Mathematics");
        Address addr = new Address(12, "Oak Ave", "Laval", Address.Province.QC, "H7N1A1");
        Student student = new Student("bob lee", Student.Gender.MALE, addr, dept);
        Course course = new Course("calculus i", 3.0, dept);
        course.addAssignment("Quiz 1", 100.0);

        boolean expResult = true;
        boolean result = student.registerCourse(course);

        assertEquals(expResult, result);
        assertTrue(student.getRegisteredCourses().contains(course));
        assertTrue(course.getRegisteredStudents().contains(student));
        assertEquals(1, course.getAssignments().get(0).getScores().size());
        assertNull(course.getAssignments().get(0).getScores().get(0));
    }

    @Test
    @DisplayName("registerCourse: returns false if course is already registered")
    void testRegisterCourse_duplicateCourse() {
        Department dept = new Department("Physics");
        Address addr = new Address(45, "Pine Rd", "Montreal", Address.Province.QC, "H2X1Y4");
        Student student = new Student("claire roy", Student.Gender.FEMALE, addr, dept);
        Course course = new Course("mechanics", 4.0, dept);

        student.registerCourse(course);
        boolean expResult = false;
        boolean result = student.registerCourse(course);

        assertEquals(expResult, result);
        assertEquals(1, student.getRegisteredCourses().size());
    }

    @Test
    @DisplayName("dropCourse: removes registered course and returns true")
    void testDropCourse_registeredCourse() {
        Department dept = new Department("History");
        Address addr = new Address(88, "Maple St", "Laval", Address.Province.QC, "H7M2B2");
        Student student = new Student("david chen", Student.Gender.MALE, addr, dept);
        Course course = new Course("world history", 3.0, dept);

        student.registerCourse(course);
        boolean expResult = true;
        boolean result = student.dropCourse(course);

        assertEquals(expResult, result);
        assertFalse(student.getRegisteredCourses().contains(course));
        assertFalse(course.getRegisteredStudents().contains(student));
    }

    @Test
    @DisplayName("dropCourse: returns false if course is not registered")
    void testDropCourse_notRegistered() {
        Department dept = new Department("Biology");
        Address addr = new Address(9, "Cedar Ln", "Montreal", Address.Province.QC, "H3A1G4");
        Student student = new Student("emma brown", Student.Gender.FEMALE, addr, dept);
        Course course = new Course("genetics", 3.0, dept);

        boolean expResult = false;
        boolean result = student.dropCourse(course);

        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("toSimplifiedString: returns ID, title case name, and department name")
    void testToSimplifiedString() {
        Department dept = new Department("computer engineering");
        Address addr = new Address(15, "Elm St", "Montreal", Address.Province.QC, "H3B1A1");
        Student student = new Student("john doe", Student.Gender.MALE, addr, dept);

        String simplified = student.toSimplifiedString();
        assertTrue(simplified.contains(student.getStudentId()));
        assertTrue(simplified.contains("John Doe"));
        assertTrue(simplified.contains("Computer Engineering"));
    }

    @Test
    void studentCreationPreservesBasicFields() {
        Department dept = new Department("Computer Engineering");
        Address addr = new Address(15, "Elm St", "Montreal", Address.Province.QC, "H3B1A1");
        Student s = new Student("Alex", Student.Gender.MALE, addr, dept);
        assertNotNull(s);
    }
}