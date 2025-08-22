package com.example.hospitalrecordsrestfullapi.service;

import com.example.hospitalrecordsrestfullapi.domain.Appointments;
import com.example.hospitalrecordsrestfullapi.domain.Doctor;
import com.example.hospitalrecordsrestfullapi.domain.Patient;
import com.example.hospitalrecordsrestfullapi.dtos.AppointmentsDto;
import com.example.hospitalrecordsrestfullapi.repo.DoctorRepo;
import com.example.hospitalrecordsrestfullapi.repo.PatientRepo;
import com.example.hospitalrecordsrestfullapi.repo.RecordRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AppointmentsService {

    @Autowired
    private PatientRepo patientRepo;
    @Autowired
    private DoctorRepo doctorRepo;
    @Autowired
    private RecordRepo recordRepo;

    //Function to convert an appointment into an AppointmentDto, ready to be output
    public AppointmentsDto convertToAppointmentDto(Appointments appointments){
        return new AppointmentsDto(
                appointments.getId(),
                appointments.getAppointmentDate(),
                appointments.getStatus(),
                appointments.getNotes(),
                appointments.getDoctor().getId(),
                appointments.getPatient().getId(),
                appointments.getMedicalRecord() != null? appointments.getMedicalRecord().getId() : null
        );
    }

    //Function to convert an appointment dto back into an Appointment
    public Appointments convertToAppointments(AppointmentsDto appointmentsDto){
        //Finding the patient, doctor and medical record by id
        //Don't need to check whether id's exist or not, as they have already been checked
        Patient patient = patientRepo.findById(appointmentsDto.getPatientId()).orElse(null);
        Doctor doctor = doctorRepo.findById(appointmentsDto.getDoctorId()).orElse(null);
        Record medicalRecord = recordRepo.findById(appointmentsDto.getRecordId()).orElse(null);
        //Making and Returning the complete appointment record
        return new Appointments(appointmentsDto.getId(),appointmentsDto.getAppointmentDate(),
                                appointmentsDto.getStatus(),appointmentsDto.getNotes(),
                                doctor,patient,medicalRecord);
    }
}
