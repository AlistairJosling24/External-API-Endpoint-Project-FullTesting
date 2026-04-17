package com.example.comp2005.controller;

import com.example.comp2005.client.Api.client;
import com.example.comp2005.model.Admission;
import com.example.comp2005.model.Patient;
import com.example.comp2005.model.RoomAllocations;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDateTime;

@RestController

@RequestMapping("/api")
public class PatientController {

    private final client apiClient;
/// /////////////////////////////////////////////////////////F1/////////////////////////////////////////////
    public List<Integer> processRooms(
            List<Admission> admissions,
            List<RoomAllocations> allocations,
            int patientId) {

        List<Integer> admissionIds = new ArrayList<>();

        for (Admission a : admissions) {
            if (a.patientID == patientId) {
                admissionIds.add(a.id);
            }
        }

        List<Integer> rooms = new ArrayList<>();

        for (RoomAllocations r : allocations) {
            if (admissionIds.contains(r.admissionID)) {
                rooms.add(r.roomID);
            }
        }

        return rooms;
    }

    public PatientController(client apiClient) {
        this.apiClient = apiClient;
    }

    @GetMapping("/patient-rooms")
    public List<Integer> getRoomsByPatient(@RequestParam int patientId) throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        // 1. Get admissions
        String json = apiClient.getData("admissions");
        Admission[] admissionsArray = mapper.readValue(json, Admission[].class);
        List<Admission> admissions = Arrays.asList(admissionsArray);

        // 2. Get admission IDs
        List<Integer> admissionIds = new ArrayList<>();
        for (Admission a : admissions) {
            if (a.patientID == patientId) {
                admissionIds.add(a.id);
            }
        }

        // 3. Get room allocations
        String json2 = apiClient.getData("RoomAllocations");
        RoomAllocations[] allocationsArray = mapper.readValue(json2, RoomAllocations[].class);
        List<RoomAllocations> allocations = Arrays.asList(allocationsArray);

        // 4. Match and extract rooms
        return processRooms(admissions, allocations, patientId);

    }

/////////////////////////////////////////////////////////////////////////////////////////////////////////
/// //////////////////////////////////F2////////////////////////////////////////////////////////////////

    public List<String> processPatientsInRoom(
            List<RoomAllocations> allocations,
            List<Admission> admissions,
            List<Patient> patients,
            int roomId,
            LocalDateTime now) {

        LocalDateTime sevenDaysAgo = now.minusDays(7);

        List<Integer> admissionIds = new ArrayList<>();

        for (RoomAllocations r : allocations) {
            LocalDateTime timeIn = LocalDateTime.parse(r.timeIn);

            if (r.roomID == roomId && timeIn.isAfter(sevenDaysAgo)) {
                admissionIds.add(r.admissionID);
            }
        }

        List<Integer> patientIds = new ArrayList<>();
        for (Admission a : admissions) {
            if (admissionIds.contains(a.id)) {
                patientIds.add(a.patientID);
            }
        }

        List<String> names = new ArrayList<>();
        for (Patient p : patients) {
            if (patientIds.contains(p.id)) {
                names.add(p.forename + " " + p.surname);
            }
        }

        return names;
    }



    @GetMapping("/room")

    public List<String> getRoomBypatient(@RequestParam int RoomID) throws Exception {

        LocalDateTime now = LocalDateTime.now();
        ObjectMapper mapper = new ObjectMapper();

        String json = apiClient.getData("/RoomAllocations");
        RoomAllocations[] allocationsArray = mapper.readValue(json, RoomAllocations[].class);
        List<RoomAllocations> allocations = Arrays.asList(allocationsArray);

        String json2 = apiClient.getData("/admissions");
        Admission[] admissionsarray = mapper.readValue(json2, Admission[].class);
        List<Admission> admissions = Arrays.asList(admissionsarray);

        String json3 = apiClient.getData("/Patients");
        Patient[] patientsarray = mapper.readValue(json3, Patient[].class);
        List<Patient> patients = Arrays.asList(patientsarray);

        return processPatientsInRoom(allocations, admissions, patients, RoomID, now);
    }

}