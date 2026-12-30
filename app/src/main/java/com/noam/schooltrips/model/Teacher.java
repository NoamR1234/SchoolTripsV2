package com.noam.schooltrips.model;

public class Teacher extends User {

    private String teacherPasscode;
    private boolean isVerified;

    // בנאי ריק - נדרש בהמשך עבור Firestore
    public Teacher() {
        setRole(UserRole.TEACHER);
    }

    public Teacher(
            String userId,
            String firstName,
            String lastName,
            String email,
            String teacherPasscode,
            boolean isVerified) {
        super(userId, firstName, lastName, email, UserRole.TEACHER);
        this.teacherPasscode = teacherPasscode;
        this.isVerified = isVerified;
    }

    public String getTeacherPasscode() {
        return teacherPasscode;
    }

    public void setTeacherPasscode(String teacherPasscode) {
        this.teacherPasscode = teacherPasscode;
    }

    public boolean isVerified() {
        return isVerified;
    }

    public void setVerified(boolean isVerified) {
        this.isVerified = isVerified;
    }
}
