package test;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = com.example.Comp2005Application.class)
@AutoConfigureMockMvc
class SystemTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testPatientRoomFlow() throws Exception {

        String rooms = mockMvc.perform(get("/api/patient-rooms")
                        .param("patientId", "1"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        String patients = mockMvc.perform(get("/api/room")
                    .param("RoomID", "3"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();


        assertFalse(rooms.isEmpty());
        assertNotNull(patients);
    }}
