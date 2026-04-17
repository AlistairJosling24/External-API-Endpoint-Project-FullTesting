package com.example.comp2005.model;

public class RoomAllocations {

    public int id;
    public int admissionID;
    public int roomID;
    public String timeIn;
    public String timeOut;

    // ✅ THIS is the missing piece
    public RoomAllocations() {
    }

    public RoomAllocations(int id, int admissionID, int roomID, String timeIn, String timeOut) {
        this.id = id;
        this.admissionID = admissionID;
        this.roomID = roomID;
        this.timeIn = timeIn;
        this.timeOut = timeOut;
    }
}