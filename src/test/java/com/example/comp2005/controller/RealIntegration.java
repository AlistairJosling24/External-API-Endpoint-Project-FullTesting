package com.example.comp2005.controller;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class RealIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    /// /////////////////////////////////////// F1 /////////////////////////////////////////////////
    @Test
    void testF1_RealAPI() throws Exception {

        mockMvc.perform(get("/api/patient-rooms")
                        .param("patientId", "1"))
                .andExpect(status().isOk())
                .andExpect(content().string(not("")))
                .andDo(result -> System.out.println(result.getResponse().getContentAsString()));
    }


    /// /////////////////////////////////////// F2 /////////////////////////////////////////////////
    @Test
    void testF2_RealAPI() throws Exception {

        mockMvc.perform(get("/api/room")
                    .param("RoomID", "1"))
                .andExpect(status().isOk())
                .andExpect(content().string(not("")))
                .andDo(result -> System.out.println(result.getResponse().getContentAsString()));


    }

    @Test
    void testF3_RealAPI() throws Exception {

        mockMvc.perform(get("/api/Lowestroom"))
                .andExpect(status().isOk())
                .andExpect(content().string(not("")))
                .andDo(result -> System.out.println(result.getResponse().getContentAsString()));


    }

    @Test
    void testF4_RealAPI() throws Exception {

        mockMvc.perform(get("/api/EmployeeWorkload"))
                .andExpect(status().isOk())
                .andExpect(content().string(not("")))
                .andDo(result -> System.out.println(result.getResponse().getContentAsString()));


    }



}