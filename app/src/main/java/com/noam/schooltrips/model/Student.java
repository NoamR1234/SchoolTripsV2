package com.noam.schooltrips.model;

public class Student extends User {

    private String grade;
    private boolean hasAllergies;
    private String allergyDetails;

    // בנאי ריק - נדרש בהמשך עבור Firestore
    public Student() {
        setRole(UserRole.STUDENT);
    }

    public Student(
            String userId,
            String firstName,
            String lastName,
            String email,
            String grade,
            boolean hasAllergies,
            String allergyDetails) {
        super(userId, firstName, lastName, email, UserRole.STUDENT);
        this.grade = grade;
        this.hasAllergies = hasAllergies;
        this.allergyDetails = allergyDetails;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public boolean hasAllergies() {
        return hasAllergies;
    }

    public void setHasAllergies(boolean hasAllergies) {
        this.hasAllergies = hasAllergies;
    }

    public String getAllergyDetails() {
        return allergyDetails;
    }

    public void setAllergyDetails(String allergyDetails) {
        this.allergyDetails = allergyDetails;
    }
}
