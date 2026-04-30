package com.example.comp2005.controller;

import com.example.comp2005.service.PatientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PatientController {

    private final PatientService service;

    public PatientController(PatientService service) {
        this.service = service;
    }

    ////////////////////////////////////////////// F1 ////////////////////////////////////////////
    @GetMapping("/patient-rooms")
    public ResponseEntity<List<Integer>> getRoomsByPatient(@RequestParam("patientId") int patientId) {
        try {
            return ResponseEntity.ok(service.getRoomsByPatient(patientId));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(List.of());
        }
    }
    ///////////////////////////////////////////// F2 //////////////////////////////////////////////
    @GetMapping("/room")
    public ResponseEntity<List<String>> getRoomByPatient(@RequestParam("RoomID") int roomID) {
        try {
            return ResponseEntity.ok(service.getPatientsInRoom(roomID));
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    ////////////////////////////////////////////// F3 ///////////////////////////////////////////
    @GetMapping("/Lowestroom")
    public ResponseEntity<List<Integer>> getLowestRoom() {
        try {
            return ResponseEntity.ok(service.getLeastUsedRooms());
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    /////////////////////////////////////// F4 ///////////////////////////////////////////////////////
    @GetMapping("/EmployeeWorkload")
    public ResponseEntity<List<String>> getEmployeeWorkload() {
        try {
            return ResponseEntity.ok(service.getEmployeeWorkload());
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }
}