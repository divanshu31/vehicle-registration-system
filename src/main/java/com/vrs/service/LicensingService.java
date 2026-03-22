package com.vrs.service;

import com.vrs.model.Examination;
import com.vrs.model.VehicleLicensing;

/**
 * LicensingService coordinates the licensing process -
 * examination first, then license issuance.
 * 
 * @author Divanshu Manchanda (25MCS0009)
 */
public class LicensingService {

    /**
     * Processes a license application end-to-end:
     * 1. Conducts examination
     * 2. If passed, issues the driving license
     * 
     * @param name    applicant name
     * @param age     applicant age
     * @param address applicant address
     * @param examScore score obtained in the driving examination
     * @return true if the license is issued, false otherwise
     */
    public boolean processLicenseApplication(String name, int age, String address, int examScore) {
        System.out.println("\n============================================");
        System.out.println("  DRIVING LICENSE APPLICATION PROCESS");
        System.out.println("============================================");

        // Step 1: Conduct Examination
        Examination exam = new Examination(name, "EXAMINER-VRS");
        boolean examPassed = exam.figureOutEligibleCandidates(examScore);

        if (!examPassed) {
            System.out.println("[Service] License DENIED - Examination not passed.");
            return false;
        }

        // Step 2: Issue License through VehicleLicensing
        VehicleLicensing licensing = new VehicleLicensing(age, name, address);
        boolean licenseIssued = licensing.provideLicenseToDrive();

        if (licenseIssued) {
            System.out.println("[Service] License application COMPLETED successfully for " + name + ".");
        } else {
            System.out.println("[Service] License DENIED - Eligibility criteria not met.");
        }

        return licenseIssued;
    }
}
