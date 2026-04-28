package com.example.comp2005.model;

public class StaffAllocations {
    public int id;
    public int admissionID;
    public int employeeID;
    public int roomID;
    public String startTime;
    public String endTime;

    public StaffAllocations(){

    }

    public StaffAllocations(int id, int admissionID, int employeeID, int roomID, String startTime, String endTime){
        this.id = id;
        this.admissionID = admissionID;
        this.employeeID = employeeID;
        this.roomID = roomID;
        this.startTime = startTime;
        this.endTime = endTime;
    }
}
