package com.vrs.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Examination class handles the driving examination process to determine 
 * eligible candidates for vehicle licensing.
 * 
 * From the class diagram:
 *   + Name      : string    (public)
 *   # Signature : (protected)
 * 
 * Methods: Figure out eligible candidates
 * 
 * @author Divanshu Manchanda (25MCS0009)
 */
public class Examination {

    // -- Attributes (as per class diagram) --
    private String name;            // Public (+) - Candidate name
    protected String signature;     // Protected (#) - Examiner's signature

    // -- Exam state --
    private int score;
    private boolean passed;
    private static final int PASSING_SCORE = 60;  // out of 100

    // -- Constructors --
    public Examination() {
        this.passed = false;
        this.score = 0;
    }

    public Examination(String name, String signature) {
        this.name = name;
        this.signature = signature;
        this.passed = false;
        this.score = 0;
    }

    // -- Core Methods (from class diagram) --

    /**
     * Figures out whether the candidate is eligible for a driving license 
     * based on their examination score.
     * 
     * @param score the examination score (0-100)
     * @return true if the candidate is eligible (score >= 60), false otherwise
     */
    public boolean figureOutEligibleCandidates(int score) {
        this.score = score;

        System.out.println("[Examination] Evaluating candidate: " + name);
        System.out.println("[Examination] Score: " + score + "/100 | Passing: " + PASSING_SCORE);

        if (score < 0 || score > 100) {
            System.out.println("[Examination] ERROR: Invalid score. Must be between 0 and 100.");
            this.passed = false;
            return false;
        }

        if (score >= PASSING_SCORE) {
            this.passed = true;
            System.out.println("[Examination] RESULT: PASS - " + name + " is eligible.");
        } else {
            this.passed = false;
            System.out.println("[Examination] RESULT: FAIL - " + name + " is not eligible.");
        }

        return this.passed;
    }

    /**
     * Batch evaluation of multiple candidates.
     * 
     * @param candidateNames list of candidate names
     * @param scores         corresponding scores
     * @return list of names of eligible candidates
     */
    public static List<String> evaluateBatch(List<String> candidateNames, List<Integer> scores) {
        List<String> eligible = new ArrayList<>();

        if (candidateNames.size() != scores.size()) {
            System.out.println("[Examination] ERROR: Mismatched candidate and score lists.");
            return eligible;
        }

        System.out.println("\n[Examination] --- Batch Evaluation ---");
        for (int i = 0; i < candidateNames.size(); i++) {
            Examination exam = new Examination(candidateNames.get(i), "AUTO-EXAMINER");
            if (exam.figureOutEligibleCandidates(scores.get(i))) {
                eligible.add(candidateNames.get(i));
            }
        }
        System.out.println("[Examination] Eligible: " + eligible.size() + "/" + candidateNames.size());
        return eligible;
    }

    // -- Getters & Setters --

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public int getScore() {
        return score;
    }

    public boolean isPassed() {
        return passed;
    }

    public static int getPassingScore() {
        return PASSING_SCORE;
    }

    @Override
    public String toString() {
        return "Examination{name='" + name + "', score=" + score + 
               ", passed=" + passed + ", signature='" + signature + "'}";
    }
}
