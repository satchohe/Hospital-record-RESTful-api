package com.example.hospitalrecordsrestfullapi.service;
import com.example.hospitalrecordsrestfullapi.domain.MedicalRecord;

import com.example.hospitalrecordsrestfullapi.domain.Appointments;
import com.example.hospitalrecordsrestfullapi.domain.Patient;
import com.example.hospitalrecordsrestfullapi.dtos.PatientDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PatientService {

    //Function to convert a Patient into a PatientDto, ready to be output
    public PatientDto convertToPatientDto(Patient patient){

        //Making the list of AppointmentIds
        List<Long> appointmentsIds = new ArrayList<>();
        for (Appointments appointments : patient.getAppointmentsList()){
            appointmentsIds.add(appointments.getId());
        }

        //Making a list of MedicalRecord Ids
        List<Long> medicalRecordIds = new ArrayList<>();
        for (MedicalRecord medicalRecord : patient.getMedicalRecords()){
            medicalRecordIds.add(medicalRecord.getId());
        }

        //Returning the PatientDto
        return new PatientDto(
                patient.getId(),
                patient.getName(),
                patient.getEmail(),
                patient.getPhoneNumber(),
                patient.getAddress(),
                appointmentsIds,
                medicalRecordIds
        );
    }
}
