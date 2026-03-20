package com.vrs.model;

/**
 * VehicleLicensing handles the issuance of driving licenses.
 * 
 * From the class diagram:
 *   + Age     : number   (public)
 *   + Name    : address  (public)  — likely "Name" with type string
 *   + Address : varchar  (public)
 * 
 * Methods: Provide license to drive
 * 
 * @author Divanshu Manchanda (25MCS0009)
 */
public class VehicleLicensing {

    // ── Attributes (as per class diagram) ──
    private int age;          // Public (+)
    private String name;      // Public (+)
    private String address;   // Public (+)

    // ── License state ──
    private boolean licenseIssued;
    private String licenseNumber;

    // ── Constants ──
    private static final int MINIMUM_DRIVING_AGE = 18;

    // ── Constructors ──
    public VehicleLicensing() {
        this.licenseIssued = false;
    }

    public VehicleLicensing(int age, String name, String address) {
        this.age = age;
        this.name = name;
        this.address = address;
        this.licenseIssued = false;
    }

    // ── Core Methods (from class diagram) ──

    /**
     * Provides a driving license to the applicant after verifying eligibility.
     * The applicant must be at least 18 years old and provide valid details.
     * 
     * @return true if the license is issued, false otherwise
     */
    public boolean provideLicenseToDrive() {
        System.out.println("[Licensing] Processing license application for: " + name);

        // Validate name
        if (name == null || name.isBlank()) {
            System.out.println("[Licensing] ERROR: Applicant name is required.");
            return false;
        }

        // Validate address
        if (address == null || address.isBlank()) {
            System.out.println("[Licensing] ERROR: Address is required.");
            return false;
        }

        // Check minimum age requirement
        if (age < MINIMUM_DRIVING_AGE) {
            System.out.println("[Licensing] REJECTED: Applicant '" + name + 
                             "' is " + age + " years old. Minimum age is " + MINIMUM_DRIVING_AGE + ".");
            return false;
        }

        // Issue the license
        this.licenseNumber = "DL-" + System.currentTimeMillis() % 100000;
        this.licenseIssued = true;
        System.out.println("[Licensing] APPROVED: License " + licenseNumber + " issued to " + name + ".");
        return true;
    }

    // ── Getters & Setters ──

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public boolean isLicenseIssued() {
        return licenseIssued;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    @Override
    public String toString() {
        return "VehicleLicensing{name='" + name + "', age=" + age + 
               ", address='" + address + "', licenseIssued=" + licenseIssued + "}";
    }
}
