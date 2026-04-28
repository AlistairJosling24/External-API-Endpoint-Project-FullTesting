package com.example.comp2005.service;

import com.example.comp2005.client.Api.client;
import com.example.comp2005.model.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class PatientService {

    private final client apiClient;
    private final ObjectMapper mapper = new ObjectMapper();

    public PatientService(client apiClient) {
        this.apiClient = apiClient;
    }

    ////////////////////////////////////F1 ///////////////////////////////////////////////////////
    public List<Integer> getRoomsByPatient(int patientId) throws Exception {

        String json = apiClient.getData("/admissions");
        Admission[] admissionsArray = mapper.readValue(json, Admission[].class);
        List<Admission> admissions = Arrays.asList(admissionsArray);

        String json2 = apiClient.getData("/RoomAllocations");
        RoomAllocations[] allocationsArray = mapper.readValue(json2, RoomAllocations[].class);
        List<RoomAllocations> allocations = Arrays.asList(allocationsArray);

        return processRooms(admissions, allocations, patientId);
    }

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

    ////////////////////////////////////// F2 ////////////////////////////////////////////
    public List<String> getPatientsInRoom(int roomId) throws Exception {

        LocalDateTime now = LocalDateTime.now();

        String json = apiClient.getData("/RoomAllocations");
        RoomAllocations[] allocationsArray = mapper.readValue(json, RoomAllocations[].class);
        List<RoomAllocations> allocations = Arrays.asList(allocationsArray);

        String json2 = apiClient.getData("/admissions");
        Admission[] admissionsArray = mapper.readValue(json2, Admission[].class);
        List<Admission> admissions = Arrays.asList(admissionsArray);

        String json3 = apiClient.getData("/Patients");
        Patient[] patientsArray = mapper.readValue(json3, Patient[].class);
        List<Patient> patients = Arrays.asList(patientsArray);

        return processPatientsInRoom(allocations, admissions, patients, roomId, now);
    }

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

    ////////////////////////////////////////// F3 //////////////////////////////////////////////
    public List<Integer> getLeastUsedRooms() throws Exception {

        String json = apiClient.getData("/RoomAllocations");
        RoomAllocations[] allocationsArray =
                mapper.readValue(json, RoomAllocations[].class);
        List<RoomAllocations> allocations = Arrays.asList(allocationsArray);

        return LeastUsedRoom(allocations);
    }

    public List<Integer> LeastUsedRoom(List<RoomAllocations> allocations) {

        Map<Integer, Integer> roomc = new HashMap<>();

        for (RoomAllocations r : allocations) {
            roomc.put(r.roomID, roomc.getOrDefault(r.roomID, 0) + 1);
        }

        int min = Integer.MAX_VALUE;

        for (int count : roomc.values()) {
            if (count < min) {
                min = count;
            }
        }

        List<Integer> result = new ArrayList<>();

        for (Map.Entry<Integer, Integer> entry : roomc.entrySet()) {
            if (entry.getValue() == min) {
                result.add(entry.getKey());
            }
        }

        return result;
    }

    /////////////////////////////////////////////// F4////////////////////////////////////////////
    public List<String> getEmployeeWorkload() throws Exception {

        String json = apiClient.getData("/Employees");
        String json2 = apiClient.getData("/Allocations");

        Employee[] employeeArray = mapper.readValue(json, Employee[].class);
        StaffAllocations[] staffArray = mapper.readValue(json2, StaffAllocations[].class);

        List<Employee> employees = Arrays.asList(employeeArray);
        List<StaffAllocations> allocations = Arrays.asList(staffArray);

        return StaffPatients(allocations, employees);
    }

    public List<String> StaffPatients(
            List<StaffAllocations> staffallocations,
            List<Employee> employee) {

        Map<Integer, Integer> patientcount = new HashMap<>();

        for (StaffAllocations s : staffallocations) {
            patientcount.put(s.employeeID,
                    patientcount.getOrDefault(s.employeeID, 0) + 1);
        }

        List<Integer> qualified = new ArrayList<>();

        for (Map.Entry<Integer, Integer> entry : patientcount.entrySet()) {
            if (entry.getValue() >= 3) {
                qualified.add(entry.getKey());
            }
        }

        List<String> result = new ArrayList<>();

        for (Employee e : employee) {
            if (qualified.contains(e.id)) {
                result.add(e.forename + " " + e.surname);
            }
        }

        return result;
    }
}