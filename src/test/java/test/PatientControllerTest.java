package test;

import com.example.comp2005.controller.PatientController;
import com.example.comp2005.model.Admission;
import com.example.comp2005.model.Patient;
import com.example.comp2005.model.RoomAllocations;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PatientControllerTest {
    @Test
    void testProcessRooms() {

        List<Admission> admissions = List.of(
                new Admission(2, 1, "2020-12-07T22:14:00", null)
        );

        List<RoomAllocations> allocations = List.of(
                new RoomAllocations(1, 2, 3, "2020-12-07T22:14:00", null)
        );

        PatientController controller = new PatientController(null);

        List<Integer> result = controller.processRooms(admissions, allocations, 1);

        assertEquals(List.of(3), result);
    }

    @Test
    void testProcessRoomsFail() {

        List<Admission> admissions = List.of(
                new Admission(2, 1, "2020-12-07T22:14:00", null)
        );

        List<RoomAllocations> allocations = List.of(
                new RoomAllocations(1, 1, 3, "2020-12-07T22:14:00", null)
        );

        PatientController controller = new PatientController(null);

        List<Integer> result = controller.processRooms(admissions, allocations, 1);

        assertTrue(result.isEmpty());
    }

    @Test
    void testprocessPatientsInRoom() {
        Patient p = new Patient();
        p.id = 1;
        p.forename = "John";
        p.surname = "Doe";
        List<Patient> patients = List.of(p);

        List<Admission> admissions = List.of(new Admission(
                2, 1, "2026-4-14T22:14:00", null));

        List<RoomAllocations> allocations = List.of(
                new RoomAllocations(1, 2, 3, "2026-04-14T22:14:00", null)
        );

        PatientController controller = new PatientController(null);

        List<String> result = controller.processPatientsInRoom(allocations, admissions, patients, 3, LocalDateTime.now());

        assertEquals(List.of("John Doe"), result);
    }

    @Test
    void testprocessPatientsInRoomFail() {
        Patient p = new Patient();
        p.id = 1;
        p.forename = "John";
        p.surname = "Doe";
        List<Patient> patients = List.of(p);

        List<Admission> admissions = List.of(new Admission(
                2, 1, "2026-4-14T22:14:00", null));

        List<RoomAllocations> allocations = List.of(
                new RoomAllocations(1, 2, 3, "2026-04-14T22:14:00", null)
        );

        PatientController controller = new PatientController(null);

        List<String> result = controller.processPatientsInRoom(allocations, admissions, patients, 2, LocalDateTime.now());

        assertTrue(result.isEmpty());
    }

}
