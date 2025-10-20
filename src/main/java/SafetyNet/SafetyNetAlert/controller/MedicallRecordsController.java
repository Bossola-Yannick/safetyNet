package SafetyNet.SafetyNetAlert.controller;

import SafetyNet.SafetyNetAlert.dto.MedicalRecordsDTO;
import SafetyNet.SafetyNetAlert.model.MedicalRecords;
import SafetyNet.SafetyNetAlert.service.MedicalRecordsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MedicallRecordsController {

    @Autowired
    MedicalRecordsService medicalRecordsService;

    @GetMapping("/medicalrecord/add")
    public MedicalRecords addMedicalRecords(MedicalRecords medicalRecords){
        return medicalRecordsService.create(medicalRecords);
    }

    public MedicalRecordsDTO updateMedicalRecords(MedicalRecordsDTO medicalRecords){
        return medicalRecordsService.update(medicalRecords);
    }

    public void medicalRecords(MedicalRecordsDTO medicalRecords){
        medicalRecordsService.delete(medicalRecords);
    }
}
