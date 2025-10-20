package SafetyNet.SafetyNetAlert.dto;

import SafetyNet.SafetyNetAlert.model.MedicalRecords;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PersonWithMedicalDTO {
    private String firstname;
    private String lastname;
    private String phone;
    private int age;
    private String fireStation;
    private MedicalRecordsDTO medical;
}
