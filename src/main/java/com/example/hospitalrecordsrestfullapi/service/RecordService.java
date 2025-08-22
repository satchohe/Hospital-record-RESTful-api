package com.example.hospitalrecordsrestfullapi.service;
import com.example.hospitalrecordsrestfullapi.domain.MedicalRecord;

import com.example.hospitalrecordsrestfullapi.domain.Patient;
import com.example.hospitalrecordsrestfullapi.dtos.RecordDto;
import com.example.hospitalrecordsrestfullapi.repo.PatientRepo;

import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RecordService {

    private final PatientRepo patientRepo;

    public RecordService(PatientRepo patientRepo) {
        this.patientRepo = patientRepo;
    }

    //Function to convert a record into a recordDto, ready to be output
    public RecordDto convertToRecordDto(MedicalRecord record) {
        return new RecordDto(
                record.getId(),
                record.getRecordDate(),
                record.getDiagnosis(),
                record.getTreatment(),
                record.getNotes(),
                record.getPatient() != null ? record.getPatient().getId() : null
        );
    }

    //Function to convert a recordDto into a record, ready to save
    public Record convertToRecord(RecordDto recordDto) {
        //Getting the patient object
        Optional<Patient> patient = patientRepo.findById(recordDto.getPatientId());
        //Returning the record
        return new Record(recordDto.getId(), recordDto.getRecordDate(),
                recordDto.getDiagnosis(), recordDto.getTreatment(),
                recordDto.getNotes(), patient);
    }
}
