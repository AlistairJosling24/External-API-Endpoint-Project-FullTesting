package com.example.comp2005.model;

public class Admission {

    public int id;
    public int patientID;
    public String admissionDate;
    public String dischargeDate;

    // ✅ REQUIRED for Jackson
    public Admission() {
    }

    public Admission(int id, int patientID, String admissionDate, String dischargeDate) {
        this.id = id;
        this.patientID = patientID;
        this.admissionDate = admissionDate;
        this.dischargeDate = dischargeDate;
    }
}