package SafetyNet.SafetyNetAlert.utils;

import SafetyNet.SafetyNetAlert.model.FireStations;
import SafetyNet.SafetyNetAlert.model.MedicalRecords;
import SafetyNet.SafetyNetAlert.model.Persons;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Objects;

@Service
public class DataJson {
    public List getDataInJson(String category) throws Exception{
        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode root = objectMapper.readTree(new ClassPathResource("data/data.json").getInputStream());
        List categoryList = List.of();
        if (Objects.equals(category, "Persons")){
            categoryList = objectMapper.readValue(root.get("persons").toString(), new TypeReference<List<Persons>>() {
            });
        }if (Objects.equals(category, "FireStations")){
            categoryList = objectMapper.readValue(root.get("firestations").toString(), new TypeReference<List<FireStations>>() {
            });
        }if (Objects.equals(category, "medicalrecords")){
            categoryList = objectMapper.readValue(root.get("medicalrecords").toString(), new TypeReference<List<MedicalRecords>>() {
            });
        }
        return categoryList;
    }
}
