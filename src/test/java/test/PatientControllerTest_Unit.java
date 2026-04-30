package test;

import com.example.comp2005.service.PatientService;
import com.example.comp2005.model.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PatientControllerTest_Unit {
    /// ///////////////////////////////////////////F1///////////////////////////////////////////////////////////////
    @Test
    void testProcessRooms() {

        List<Admission> admissions = List.of(
                new Admission(2, 1, "2020-12-07T22:14:00", null)
        );

        List<RoomAllocations> allocations = List.of(
                new RoomAllocations(1, 2, 3, "2020-12-07T22:14:00", null)
        );

        PatientService controller = new PatientService(null);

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

        PatientService controller = new PatientService(null);

        List<Integer> result = controller.processRooms(admissions, allocations, 1);

        assertTrue(result.isEmpty());
    }

    @Test
    void testProcessRoomsMultipleResults() {
        List<Admission> admissions = List.of(
                new Admission(1, 1, "", null),
                new Admission(2, 1, "", null)
        );

        List<RoomAllocations> allocations = List.of(
                new RoomAllocations(1, 1, 3, "", null),
                new RoomAllocations(2, 2, 4, "", null)
        );

        PatientService controller = new PatientService(null);

        List<Integer> result = controller.processRooms(admissions, allocations, 1);

        assertEquals(List.of(3, 4), result);
    }

    @Test
    void testProcessRoomsEmptyInput() {
        PatientService controller = new PatientService(null);

        List<Integer> result = controller.processRooms(List.of(), List.of(), 1);

        assertTrue(result.isEmpty());
    }

    @Test
    void testDuplicateAdmissions() {
        List<Admission> admissions = List.of(
                new Admission(1, 1, "", null),
                new Admission(1, 1, "", null)
        );

        List<RoomAllocations> allocations = List.of(
                new RoomAllocations(1, 1, 3, "", null)
        );

        PatientService controller = new PatientService(null);

        List<Integer> result = controller.processRooms(admissions, allocations, 1);

        assertEquals(List.of(3), result);
    }

    @Test
    void testProcessRoomsNullInputs() {
        PatientService controller = new PatientService(null);

        assertThrows(NullPointerException.class, () ->
                controller.processRooms(null, null, 1)
        );
    }
/// //////////////////////////////////////////F2///////////////////////////////////////////////////////////////
    @Test
    void testProcessPatientsInRoom() {
        Patient p = new Patient();
        p.id = 1;
        p.forename = "John";
        p.surname = "Doe";
        List<Patient> patients = List.of(p);

        List<Admission> admissions = List.of(new Admission(
                2, 1, "2026-04-30T22:14:00", null));

        List<RoomAllocations> allocations = List.of(
                new RoomAllocations(1, 2, 3, "2026-04-30T22:14:00", null)
        );

        PatientService controller = new PatientService(null);

        List<String> result = controller.processPatientsInRoom(allocations, admissions, patients, 3, LocalDateTime.now());

        assertEquals(List.of("John Doe"), result);
    }

    @Test
    void testProcessPatientsInRoomFail() {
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

        PatientService controller = new PatientService(null);

        List<String> result = controller.processPatientsInRoom(allocations, admissions, patients, 2, LocalDateTime.now());

        assertTrue(result.isEmpty());
    }

    @Test
    void testExactlySevenDays() {
        LocalDateTime now = LocalDateTime.now();

        RoomAllocations r = new RoomAllocations(1, 2, 3,
                now.minusDays(7).toString(), null
        );

        Admission a = new Admission(2, 1, "", null);

        Patient p = new Patient();
        p.id = 1;
        p.forename = "John";
        p.surname = "Doe";

        PatientService controller = new PatientService(null);

        List<String> result = controller.processPatientsInRoom(
                List.of(r), List.of(a), List.of(p), 3, now
        );

        assertTrue(result.isEmpty());
    }

    @Test
    void testFutureDateStillIncluded() {
        LocalDateTime now = LocalDateTime.now();

        RoomAllocations r = new RoomAllocations(1, 2, 3,
                now.plusDays(1).toString(), null
        );

        Admission a = new Admission(2, 1, "", null);

        Patient p = new Patient();
        p.id = 1;
        p.forename = "John";
        p.surname = "Doe";

        PatientService controller = new PatientService(null);

        List<String> result = controller.processPatientsInRoom(
                List.of(r), List.of(a), List.of(p), 3, now
        );

        assertEquals(List.of("John Doe"), result);
    }

    @Test
    void testInvalidDateFormat() {
        RoomAllocations r = new RoomAllocations(
                1, 2, 3, "invalid", null
        );

        PatientService controller = new PatientService(null);

        assertThrows(Exception.class, () -> controller.processPatientsInRoom(
                        List.of(r), List.of(), List.of(), 3, LocalDateTime.now()
                )
        );
    }

    @Test
    void testPatientNotInPatientList() {
        List<Admission> admissions = List.of(
                new Admission(2, 1, "", null)
        );

        List<RoomAllocations> allocations = List.of(
                new RoomAllocations(1, 2, 3, LocalDateTime.now().toString(), null)
        );

        List<Patient> patients = List.of();

        PatientService controller = new PatientService(null);

        List<String> result = controller.processPatientsInRoom(
                allocations, admissions, patients, 3, LocalDateTime.now()
        );

        assertTrue(result.isEmpty());
    }
/// //////////////////////////////////////////F3////////////////////////////////////////////////////////////////////

    @Test
    void TestLeastUsedRoom (){
        List<RoomAllocations> allocations = List.of(
                new RoomAllocations(1, 2, 3, "2026-04-14T22:14:00", null),
                new RoomAllocations(2, 3, 3, "2026-04-14T22:14:00", null),
                new RoomAllocations(3, 4, 2, "2026-04-14T22:14:00", null)
        )
                ;
        PatientService controller = new PatientService(null);

        List<Integer> result = controller.LeastUsedRoom(allocations);

        assertEquals(List.of(2), result);
    }

    @Test
    void TestLeastUsedRoomMultiple (){
        List<RoomAllocations> allocations = List.of(
                new RoomAllocations(1, 2, 3, "2026-04-14T22:14:00", null),
                new RoomAllocations(2, 3, 2, "2026-04-14T22:14:00", null),
                new RoomAllocations(3, 4, 1, "2026-04-14T22:14:00", null)
        )
                ;
        PatientService controller = new PatientService(null);

        List<Integer> result = controller.LeastUsedRoom(allocations);

        assertEquals(List.of(1,2,3), result);
    }

    @Test
    void testLeastUsedRoomEmpty() {
        PatientService controller = new PatientService(null);

        List<Integer> result = controller.LeastUsedRoom(List.of());

        assertTrue(result.isEmpty());
    }

    @Test
    void testLeastUsedRoomSingle() {
        List<RoomAllocations> allocations = List.of(
                new RoomAllocations(1, 2, 5, "", null)
        );

        PatientService controller = new PatientService(null);

        List<Integer> result = controller.LeastUsedRoom(allocations);

        assertEquals(List.of(5), result);
    }

    @Test
    void testAllRoomsEqualUsage() {
        List<RoomAllocations> allocations = List.of(
                new RoomAllocations(1, 1, 1, "", null),
                new RoomAllocations(2, 2, 2, "", null),
                new RoomAllocations(3, 3, 3, "", null)
        );

        PatientService controller = new PatientService(null);

        List<Integer> result = controller.LeastUsedRoom(allocations);

        assertEquals(List.of(1, 2, 3), result);
    }
/// //////////////////////////////////////////////F4///////////////////////////////////////////////////////////////////////////////
    @Test
    void testEmployeeWorload() {
        Employee e = new Employee();
        e.id = 1;
        e.forename = "John";
        e.surname = "Doe";

        StaffAllocations a = new StaffAllocations();
        List<Employee> employees = List.of(e);

        List<StaffAllocations> allocations = List.of(
                new StaffAllocations(1, 100, 1, 10, "2026-04-14T10:00:00", null),
                new StaffAllocations(2, 101, 1, 10, "2026-04-14T11:00:00", null),
                new StaffAllocations(3, 102, 1, 10, "2026-04-14T12:00:00", null)
        );


        PatientService controller = new PatientService(null);

        List<String> result = controller.StaffPatients(allocations, employees);

        assertEquals(List.of("John Doe"), result);
    }


    @Test
    void testEmployeeWorloadNoPassingEmployees() {
        Employee e = new Employee();
        e.id = 1;
        e.forename = "John";
        e.surname = "Doe";

        StaffAllocations a = new StaffAllocations();
        List<Employee> employees = List.of(e);

        List<StaffAllocations> allocations = List.of(
                new StaffAllocations(1, 100, 1, 10, "2026-04-14T10:00:00", null),
                new StaffAllocations(2, 101, 1, 10, "2026-04-14T11:00:00", null)

        );


        PatientService controller = new PatientService(null);

        List<String> result = controller.StaffPatients(allocations, employees);

        assertTrue(result.isEmpty());
    }

    @Test
    void testMultipleStaffQualified() {
        Employee e1 = new Employee(1, "Doe", "John");
        Employee e2 = new Employee(2, "Josling", "Alistair");

        List<StaffAllocations> allocations = List.of(
                new StaffAllocations(1, 1, 1, 1, "", ""),
                new StaffAllocations(2, 2, 1, 1, "", ""),
                new StaffAllocations(3, 3, 1, 1, "", ""),

                new StaffAllocations(4, 4, 2, 1, "", ""),
                new StaffAllocations(5, 5, 2, 1, "", ""),
                new StaffAllocations(6, 6, 2, 1, "", "")
        );

        PatientService controller = new PatientService(null);

        List<String> result = controller.StaffPatients(allocations, List.of(e1, e2));

        assertEquals(List.of("John Doe", "Alistair Josling"), result);
    }



    @Test
    void testEmployeeWithNoAllocations() {
        Employee e = new Employee(1, "Doe", "John");

        PatientService controller = new PatientService(null);

        List<String> result = controller.StaffPatients(List.of(), List.of(e));

        assertTrue(result.isEmpty());
    }

}
