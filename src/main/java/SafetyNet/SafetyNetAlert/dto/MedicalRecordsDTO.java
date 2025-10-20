package SafetyNet.SafetyNetAlert.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class MedicalRecordsDTO {
    private List<String> medications;
    private List<String> allergies;
}
