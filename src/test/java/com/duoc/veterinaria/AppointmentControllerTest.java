package com.duoc.veterinaria;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;
import com.duoc.veterinaria.appointment.AppointmentService;
import com.duoc.veterinaria.appointment.AppointmentController;
import com.duoc.veterinaria.appointment.Appointment;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.time.LocalDate;
import java.time.LocalTime;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class AppointmentControllerTest {

    @Mock
    private AppointmentService appointmentService;

    @InjectMocks
    private AppointmentController appointmentController;

    public AppointmentControllerTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllAppointments() {
        Appointment apt1 = new Appointment();
        apt1.setId(1L);
        apt1.setReason("Control");
        apt1.setVeterinarian("Dr. López");
        apt1.setDate(LocalDate.of(2025, 1, 15));
        apt1.setTime(LocalTime.of(10, 0));

        Appointment apt2 = new Appointment();
        apt2.setId(2L);
        apt2.setReason("Vacuna");
        apt2.setVeterinarian("Dra. Martínez");
        apt2.setDate(LocalDate.of(2025, 1, 16));
        apt2.setTime(LocalTime.of(11, 0));

        when(appointmentService.getAllAppointments()).thenReturn(Arrays.asList(apt1, apt2));

        List<Appointment> result = appointmentController.getAllAppointments();

        assertEquals(2, result.size());
        assertEquals("Control", result.get(0).getReason());
        verify(appointmentService, times(1)).getAllAppointments();
    }

    @Test
    void testGetAppointmentById() {
        Appointment apt = new Appointment();
        apt.setId(1L);
        apt.setReason("Control");
        apt.setVeterinarian("Dr. López");

        when(appointmentService.getAppointmentById(1L)).thenReturn(Optional.of(apt));

        ResponseEntity<Appointment> result = appointmentController.getAppointmentById(1L);

        assertEquals("Control", result.getBody().getReason());
        verify(appointmentService, times(1)).getAppointmentById(1L);
    }

    @Test
    void testSaveAppointment() {
        Appointment apt = new Appointment();
        apt.setReason("Control");
        apt.setVeterinarian("Dr. López");

        when(appointmentService.saveAppointment(apt)).thenReturn(apt);

        Appointment result = appointmentController.saveAppointment(apt);

        assertEquals("Control", result.getReason());
        verify(appointmentService, times(1)).saveAppointment(apt);
    }

    @Test
    void testDeleteAppointment() {
        appointmentController.deleteAppointment(1L);
        verify(appointmentService, times(1)).deleteAppointment(1L);
    }
}