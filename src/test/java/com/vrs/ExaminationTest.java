package com.vrs;

import com.vrs.model.Examination;
import org.junit.jupiter.api.*;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Examination class.
 * 
 * @author Divanshu Manchanda (25MCS0009)
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ExaminationTest {

    // ── Test Case 1: Eligible candidate (score >= 60) ──
    @Test
    @Order(1)
    @DisplayName("TC-22: Candidate with score >= 60 should be eligible")
    void testEligibleCandidate() {
        Examination exam = new Examination("Divanshu", "EXAMINER-1");
        boolean result = exam.figureOutEligibleCandidates(85);

        assertTrue(result, "Candidate with score 85 should pass");
        assertTrue(exam.isPassed(), "Passed flag should be true");
    }

    // ── Test Case 2: Ineligible candidate (score < 60) ──
    @Test
    @Order(2)
    @DisplayName("TC-23: Candidate with score < 60 should be ineligible")
    void testIneligibleCandidate() {
        Examination exam = new Examination("FailStudent", "EXAMINER-1");
        boolean result = exam.figureOutEligibleCandidates(40);

        assertFalse(result, "Candidate with score 40 should fail");
        assertFalse(exam.isPassed(), "Passed flag should be false");
    }

    // ── Test Case 3: Boundary score (exactly 60) ──
    @Test
    @Order(3)
    @DisplayName("TC-24: Candidate with score exactly 60 should pass")
    void testBoundaryScore() {
        Examination exam = new Examination("BoundaryCandidate", "EXAMINER-1");
        boolean result = exam.figureOutEligibleCandidates(60);

        assertTrue(result, "Candidate with exactly passing score should pass");
    }

    // ── Test Case 4: Invalid score ──
    @Test
    @Order(4)
    @DisplayName("TC-25: Invalid score (> 100) should return false")
    void testInvalidScore() {
        Examination exam = new Examination("InvalidScore", "EXAMINER-1");
        boolean result = exam.figureOutEligibleCandidates(150);

        assertFalse(result, "Invalid score should be rejected");
    }

    // ── Test Case 5: Batch evaluation ──
    @Test
    @Order(5)
    @DisplayName("TC-26: Batch evaluation should correctly filter eligible candidates")
    void testBatchEvaluation() {
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");
        List<Integer> scores = Arrays.asList(80, 45, 60, 90);

        List<String> eligible = Examination.evaluateBatch(names, scores);

        assertEquals(3, eligible.size(), "3 out of 4 candidates should be eligible");
        assertTrue(eligible.contains("Alice"));
        assertFalse(eligible.contains("Bob"));
        assertTrue(eligible.contains("Charlie"));
        assertTrue(eligible.contains("David"));
    }
}
