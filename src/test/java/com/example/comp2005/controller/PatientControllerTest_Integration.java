package com.example.comp2005.controller;

import com.example.comp2005.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PatientController.class)
class PatientControllerTest_Integration {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PatientService service;

    //////////////////////////////////////////////////F1///////////////////////////////////////////////////////
    @Test
    void testGetRoomsByPatient() throws Exception {
        when(service.getRoomsByPatient(1)).thenReturn(List.of(3));

        mockMvc.perform(get("/api/patient-rooms").param("patientId", "1"))
                .andExpect(status().isOk())
                .andExpect(content().json("[3]"));
    }

    @Test
    void testRoomAllocationWithoutMatchingAdmission() throws Exception {
        when(service.getRoomsByPatient(1)).thenReturn(List.of());

        mockMvc.perform(get("/api/patient-rooms").param("patientId", "1"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void testMissingParameter() throws Exception {
        mockMvc.perform(get("/api/patient-rooms"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testInvalidParameterType() throws Exception {
        mockMvc.perform(get("/api/patient-rooms")
                        .param("patientId", "ahyhgghy"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testNullApiResponse() throws Exception {
        when(service.getRoomsByPatient(1)).thenThrow(new RuntimeException());

        mockMvc.perform(get("/api/patient-rooms").param("patientId", "1"))
                .andExpect(status().is5xxServerError());
    }

    @Test
    void testSecondApiFails() throws Exception {
        when(service.getRoomsByPatient(1)).thenThrow(new RuntimeException());

        mockMvc.perform(get("/api/patient-rooms").param("patientId", "1"))
                .andExpect(status().is5xxServerError());
    }

    @Test
    void testInvalidJsonFromApi() throws Exception {
        when(service.getRoomsByPatient(1)).thenThrow(new RuntimeException());

        mockMvc.perform(get("/api/patient-rooms").param("patientId", "1"))
                .andExpect(status().is5xxServerError());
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
    void testMissingParameterF2() throws Exception {
        mockMvc.perform(get("/api/room"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testInvalidParameterTypeF2() throws Exception {
        mockMvc.perform(get("/api/room")
                        .param("RoomID", "ahyhgghy"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testInvalidJsonFromApiF2() throws Exception {
        when(service.getPatientsInRoom(1)).thenThrow(new RuntimeException());

        mockMvc.perform(get("/api/room").param("RoomID", "1"))
                .andExpect(status().is5xxServerError());
    }

    @Test
    void testNullApiResponseF2() throws Exception {
        when(service.getPatientsInRoom(1)).thenThrow(new RuntimeException());

        mockMvc.perform(get("/api/room").param("RoomID", "1"))
                .andExpect(status().is5xxServerError());
    }

    @Test
    void testSecondApiFailsF2() throws Exception {
        when(service.getPatientsInRoom(1)).thenThrow(new RuntimeException());

        mockMvc.perform(get("/api/room").param("RoomID", "1"))
                .andExpect(status().is5xxServerError());
    }

    @Test
    void testThirdApiFailsF2() throws Exception {
        when(service.getPatientsInRoom(1)).thenThrow(new RuntimeException());

        mockMvc.perform(get("/api/room").param("RoomID", "1"))
                .andExpect(status().is5xxServerError());
    }

    @Test
    void testGetPatientsInRoomTimeTest() throws Exception {
        when(service.getPatientsInRoom(3)).thenReturn(List.of());

        mockMvc.perform(get("/api/room").param("RoomID", "3"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void testGetPatientsInRoomExact7DaysTimeTest() throws Exception {
        when(service.getPatientsInRoom(3)).thenReturn(List.of("John Doe"));

        mockMvc.perform(get("/api/room").param("RoomID", "3"))
                .andExpect(status().isOk())
                .andExpect(content().json("[\"John Doe\"]"));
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
        when(service.getLeastUsedRooms()).thenThrow(new RuntimeException());

        mockMvc.perform(get("/api/Lowestroom"))
                .andExpect(status().is5xxServerError());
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
        when(service.getEmployeeWorkload()).thenThrow(new RuntimeException());

        mockMvc.perform(get("/api/EmployeeWorkload"))
                .andExpect(status().is5xxServerError());
    }

    @Test
    void testNullApiResponseF4() throws Exception {
        when(service.getEmployeeWorkload()).thenThrow(new RuntimeException());

        mockMvc.perform(get("/api/EmployeeWorkload"))
                .andExpect(status().is5xxServerError());
    }
}