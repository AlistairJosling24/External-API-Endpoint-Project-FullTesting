package com.example.comp2005.controller;

import com.example.comp2005.client.Api.client;
import com.example.comp2005.model.Admission;
import com.example.comp2005.model.Patient;
import com.example.comp2005.model.RoomAllocations;
import com.example.comp2005.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PatientController.class)
class Mock_IntegrationTests {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PatientService service;

    //////////////////////////////////////////////////F1///////////////////////////////////////////////////////
    @Test
    void testGetRoomsByPatient_validResponse() throws Exception {
        when(service.getRoomsByPatient(1)).thenReturn(List.of(3));

        mockMvc.perform(get("/api/patient-rooms").param("patientId", "1"))
                .andExpect(status().isOk())
                .andExpect(content().json("[3]"));
    }

    @Test
    void testGetRoomsByPatient_patientNotFound() throws Exception {
        when(service.getRoomsByPatient(1)).thenReturn(List.of());

        mockMvc.perform(get("/api/patient-rooms").param("patientId", "1"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void testGetRoomsByPatient_missingParameter() throws Exception {
        mockMvc.perform(get("/api/patient-rooms"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testGetRoomsByPatient_emptyParameter() throws Exception {
        mockMvc.perform(get("/api/patient-rooms").param("patientId", ""))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testInvalidParameterType() throws Exception {
        mockMvc.perform(get("/api/patient-rooms")
                        .param("patientId", "ahyhgghy"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testFirstApiFailsF1() throws Exception {

        client apiClient = mock(client.class);

        when(apiClient.getData("/admissions"))
                .thenThrow(new RuntimeException("API failure"));


        PatientService service = new PatientService(apiClient);

        assertThrows(RuntimeException.class, () ->
                service.getRoomsByPatient(1)
        );
    }

    @Test
    void testSecondApiFailsF1() throws Exception {

        client apiClient = mock(client.class);

        when(apiClient.getData("/admissions"))
                .thenReturn("[{\"id\":1,\"patientID\":1,\"admissionDate\":\"\",\"dischargeDate\":null}]");

        when(apiClient.getData("/RoomAllocations"))
                .thenThrow(new RuntimeException("API failure"));

        PatientService service = new PatientService(apiClient);

        assertThrows(RuntimeException.class, () ->
                service.getRoomsByPatient(1)
        );
    }

    @Test
    void testInvalidJsonFromApi_F1() throws Exception {

        client apiClient = mock(client.class);

        when(apiClient.getData("/admissions"))
                .thenReturn("INVALID JSON");

        when(apiClient.getData("/RoomAllocations"))
                .thenReturn("[]");

        PatientService service = new PatientService(apiClient);

        assertThrows(Exception.class, () ->
                service.getRoomsByPatient(1)
        );
    }

    @Test
    void testDuplicateRoomsReturned() throws Exception {
        when(service.getRoomsByPatient(1)).thenReturn(List.of(3, 3));

        mockMvc.perform(get("/api/patient-rooms").param("patientId", "1"))
                .andExpect(status().isOk())
                .andExpect(content().json("[3,3]"));
    }

    //////////////////////////////////F2///////////////////////////////////////////////////////////////
    @Test
    void testGetPatientsInRoom() throws Exception {
        when(service.getPatientsInRoom(3)).thenReturn(List.of("John Doe"));

        mockMvc.perform(get("/api/room").param("RoomID", "3"))
                .andExpect(status().isOk())
                .andExpect(content().json("[\"John Doe\"]"));
    }

    @Test
    void testNoPatientsInRoom() throws Exception {
        when(service.getPatientsInRoom(3)).thenReturn(List.of());

        mockMvc.perform(get("/api/room").param("RoomID", "3"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void testGetPatientsInRoom_missingParameter() throws Exception {
        mockMvc.perform(get("/api/room"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testGetPatientsInRoom_emptyParameter() throws Exception {
        mockMvc.perform(get("/api/room").param("RoomID", ""))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testInvalidParameterTypeF2() throws Exception {
        mockMvc.perform(get("/api/room")
                        .param("RoomID", "ahyhgghy"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testInvalidJsonFromApi_F2() throws Exception {

        client apiClient = mock(client.class);

        when(apiClient.getData("/RoomAllocations"))
                .thenReturn("Invalid JSON");

        PatientService service = new PatientService(apiClient);

        assertThrows(Exception.class, () ->
                service.getPatientsInRoom(1)
        );
    }

    @Test
    void testFirstApiFailsF2() throws Exception {

        client apiClient = mock(client.class);

        when(apiClient.getData("/RoomAllocations"))
                .thenThrow(new RuntimeException("API failure"));
        when(apiClient.getData("/admissions"))
                .thenReturn("[]");

        when(apiClient.getData("/Patients"))
                .thenReturn("[]");

        PatientService service = new PatientService(apiClient);

        assertThrows(RuntimeException.class, () ->
                service.getPatientsInRoom(3)
        );
    }

    @Test
    void testSecondApiFailsF2() throws Exception {

        client apiClient = mock(client.class);

        when(apiClient.getData("/RoomAllocations"))
                .thenReturn("[{\"id\":1,\"admissionID\":2,\"roomID\":3,\"timeIn\":\"2026-04-15T04:20:00\",\"timeOut\":null}]");

        when(apiClient.getData("/admissions"))
                .thenThrow(new RuntimeException("API failure"));

        when(apiClient.getData("/Patients"))
                .thenReturn("[]");

        PatientService service = new PatientService(apiClient);

        assertThrows(RuntimeException.class, () ->
                service.getPatientsInRoom(3)
        );
    }

    @Test
    void ThirdApiFailsF2() throws Exception {

        client apiClient = mock(client.class);

        when(apiClient.getData("/RoomAllocations"))
                .thenReturn("[{\"id\":1,\"admissionID\":2,\"roomID\":3,\"timeIn\":\"2026-04-15T04:20:00\",\"timeOut\":null}]");

        when(apiClient.getData("/admissions"))
                .thenReturn("[{\"id\":1,\"patientID\":1,\"admissionDate\":\"\",\"dischargeDate\":null}]");


        when(apiClient.getData("/Patients"))
                .thenThrow(new RuntimeException("API Failure"));

        PatientService service = new PatientService(apiClient);

        assertThrows(RuntimeException.class, () ->
                service.getPatientsInRoom(3)
        );
    }

    @Test
    void testPatientsExcludedOutside7Days() {

        LocalDateTime now = LocalDateTime.now();

        RoomAllocations r = new RoomAllocations(
                1, 2, 3,
                now.minusDays(8).toString(), null
        );

        Admission a = new Admission(2, 1, "", null);

        Patient p = new Patient();
        p.id = 1;
        p.forename = "John";
        p.surname = "Doe";

        PatientService service = new PatientService(null);

        List<String> result = service.processPatientsInRoom(
                List.of(r), List.of(a), List.of(p), 3, now
        );

        assertTrue(result.isEmpty());
    }

    @Test
    void testPatientsAtExact7DayBoundaryExcluded() {

        LocalDateTime now = LocalDateTime.now();

        RoomAllocations r = new RoomAllocations(
                1, 2, 3,
                now.minusDays(7).toString(), null
        );

        Admission a = new Admission(2, 1, "", null);

        Patient p = new Patient();
        p.id = 1;
        p.forename = "John";
        p.surname = "Doe";

        PatientService service = new PatientService(null);

        List<String> result = service.processPatientsInRoom(
                List.of(r), List.of(a), List.of(p), 3, now
        );

        assertTrue(result.isEmpty());
    }

    @Test
    void testGetPatientsInRoom_serviceFailure() throws Exception {
        when(service.getPatientsInRoom(1)).thenThrow(new RuntimeException());

        mockMvc.perform(get("/api/room").param("RoomID", "1"))
                .andExpect(status().is5xxServerError());
    }
    /////////////////////////////////////// F3 ////////////////////////////////////////////////////////
    @Test
    void testLeastUsedRoom() throws Exception {
        when(service.getLeastUsedRooms()).thenReturn(List.of(2));

        mockMvc.perform(get("/api/Lowestroom"))
                .andExpect(status().isOk())
                .andExpect(content().json("[2]"));
    }

    @Test
    void testInvalidJsonFromApiF3() throws Exception {

        client apiClient = mock(client.class);

        when(apiClient.getData("/RoomAllocations"))
                .thenReturn("Invalid JSON");

        PatientService service = new PatientService(apiClient);

        assertThrows(Exception.class, () ->
                service.getLeastUsedRooms()
        );
    }

    @Test
    void testNullApiResponseF3() throws Exception {
        when(service.getLeastUsedRooms()).thenThrow(new RuntimeException());

        mockMvc.perform(get("/api/Lowestroom"))
                .andExpect(status().is5xxServerError());
    }

    @Test
    void testLeastUsedRoomMultiple() throws Exception {
        when(service.getLeastUsedRooms()).thenReturn(List.of(3, 2));

        mockMvc.perform(get("/api/Lowestroom"))
                .andExpect(status().isOk())
                .andExpect(content().json("[3,2]"));
    }

    /////////////////////////////////////F4///////////////////////////////////////////////////////
    @Test
    void testEmployeeWorkloadExact() throws Exception {
        when(service.getEmployeeWorkload()).thenReturn(List.of("John Doe"));

        mockMvc.perform(get("/api/EmployeeWorkload"))
                .andExpect(status().isOk())
                .andExpect(content().json("[\"John Doe\"]"));
    }

    @Test
    void testNoValidEmployee() throws Exception {
        when(service.getEmployeeWorkload()).thenReturn(List.of());

        mockMvc.perform(get("/api/EmployeeWorkload"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void testInvalidJsonFromApiF4() throws Exception {
        client apiClient = mock(client.class);

        when(apiClient.getData("/Employees")).thenReturn("Invalid JSON");
        when(apiClient.getData("/Allocations")).thenReturn("[]");

        PatientService service = new PatientService(apiClient);

        assertThrows(Exception.class, () ->
                service.getEmployeeWorkload()
        );
    }

    @Test
    void testNullApiResponseF4() throws Exception {
        when(service.getEmployeeWorkload()).thenThrow(new RuntimeException());

        mockMvc.perform(get("/api/EmployeeWorkload"))
                .andExpect(status().is5xxServerError());
    }
}