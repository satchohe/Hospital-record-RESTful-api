package com.example.hospitalrecordsrestfullapi.service;

import com.example.hospitalrecordsrestfullapi.domain.Appointments;
import com.example.hospitalrecordsrestfullapi.domain.Doctor;
import com.example.hospitalrecordsrestfullapi.dtos.DoctorDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DoctorService {

    //Function to convert a Doctor into a DoctorDto, ready to be output
    public DoctorDto convertToDoctorDto(Doctor doctor){

        //Making the list of AppointmentIds
        List<Long> appointmentsIds = new ArrayList<>();
        for (Appointments appointments : doctor.getAppointmentsList()){
            appointmentsIds.add(appointments.getId());
        }

        //Returning the DoctorDto
        return new DoctorDto(
                doctor.getId(),
                doctor.getName(),
                doctor.getSpecialisation(),
                doctor.getEmail(),
                doctor.getPhoneNumber(),
                appointmentsIds
        );
    }
}
