package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DepartmentTest {

    @Test
    @DisplayName("isDepartmentNameValid: valid name with letters and spaces")
    void testIsDepartmentNameValid_validName() {
        String departmentName = "Computer Science";
        boolean expResult = true;
        boolean result = Department.isDepartmentNameValid(departmentName);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("isDepartmentNameValid: empty string")
    void testIsDepartmentNameValid_emptyString() {
        String departmentName = "";
        boolean expResult = false;
        boolean result = Department.isDepartmentNameValid(departmentName);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("isDepartmentNameValid: null input")
    void testIsDepartmentNameValid_null() {
        String departmentName = null;
        boolean expResult = false;
        boolean result = Department.isDepartmentNameValid(departmentName);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("isDepartmentNameValid: contains digits")
    void testIsDepartmentNameValid_containsDigit() {
        String departmentName = "CS101";
        boolean expResult = false;
        boolean result = Department.isDepartmentNameValid(departmentName);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("isDepartmentNameValid: contains symbol")
    void testIsDepartmentNameValid_containsSymbol() {
        String departmentName = "Math & Stats";
        boolean expResult = false;
        boolean result = Department.isDepartmentNameValid(departmentName);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("Department constructor: valid name formats title case and assigns ID")
    void testConstructor_validDepartment() {
        Department dept = new Department("computer science");
        assertNotNull(dept.getDepartmentId());
        assertTrue(dept.getDepartmentId().startsWith("D"));
        assertEquals("Computer Science", dept.getDepartmentName());
    }

    @Test
    @DisplayName("Department constructor: invalid name sets fields to null")
    void testConstructor_invalidDepartment() {
        Department dept = new Department("Dept 123");
        assertNull(dept.getDepartmentId());
        assertNull(dept.getDepartmentName());
    }

    @Test
    @DisplayName("setDepartmentName: valid update converts to title case")
    void testSetDepartmentName_validUpdate() {
        Department dept = new Department("mathematics");
        dept.setDepartmentName("applied mathematics");
        assertEquals("Applied Mathematics", dept.getDepartmentName());
    }
}