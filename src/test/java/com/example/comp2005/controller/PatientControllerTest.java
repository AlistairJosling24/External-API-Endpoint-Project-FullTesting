package com.example.comp2005.controller;

import com.example.comp2005.client.Api.client;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PatientController.class)
class PatientControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private client apiClient;

    @Test
    void testGetRoomsByPatient() throws Exception {

        when(apiClient.getData("admissions"))
                .thenReturn("[{\"id\":1,\"patientID\":1}]");

        when(apiClient.getData("RoomAllocations"))
                .thenReturn("[]");

        mockMvc.perform(get("/api/patient-rooms")
                        .param("patientId", "1"))
                .andExpect(status().isOk());
    }

    @Test
    void testGetPatientsInRoom() throws Exception {

        // admissions
        when(apiClient.getData("/admissions"))
                .thenReturn("[{\"id\":2,\"patientID\":1,\"admissionDate\":\"2026-04-14T22:14:00\",\"dischargeDate\":null}]");

        // room allocations
        when(apiClient.getData("/RoomAllocations"))
                .thenReturn("[{\"id\":1,\"admissionID\":2,\"roomID\":3,\"timeIn\":\"2026-04-14T22:14:00\",\"timeOut\":null}]");

        // patients
        when(apiClient.getData("/Patients"))
                .thenReturn("[{\"id\":1,\"forename\":\"John\",\"surname\":\"Doe\"}]");

        mockMvc.perform(get("/api/room")
                        .param("RoomID", "3"))   // MUST match exactly
                .andExpect(status().isOk())
                .andExpect(content().json("[\"John Doe\"]"));
    }
}