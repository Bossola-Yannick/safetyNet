package SafetyNet.SafetyNetAlert.service;

import SafetyNet.SafetyNetAlert.dto.MedicalRecordsDTO;
import SafetyNet.SafetyNetAlert.dto.PersonPhoneDTO;
import SafetyNet.SafetyNetAlert.dto.PersonWithMedicalDTO;
import SafetyNet.SafetyNetAlert.model.FireStations;
import SafetyNet.SafetyNetAlert.model.MedicalRecords;
import SafetyNet.SafetyNetAlert.model.Persons;
import SafetyNet.SafetyNetAlert.utils.CalculateAge;
import org.springframework.stereotype.Service;
import SafetyNet.SafetyNetAlert.utils.DataJson;


import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class FireStationsService {
    private final DataJson data;

    public FireStationsService(DataJson data) {
        this.data = data;
    }

    private List<Persons> initPersonsList() throws Exception {
        return data.getDataInJson("Persons");
    }

    private List<FireStations> initFireSationList() throws Exception {
        return data.getDataInJson("FireStations");
    }

    private List<MedicalRecords> initMedicalRecordsList() throws Exception {
        return data.getDataInJson("medicalrecords");
    }

    /**
     * Retourne la liste des personnes par caserne retourne Nom, prénom, adresse, num de tel
     * TODO doit faire le décompte adultes/enfants
     */
    public List<Persons> getAllPersonByFireStation(String num) throws Exception {
        List<Persons> personsList = initPersonsList();
        List<FireStations> fireStationsList = initFireSationList();
        List<Persons> personsAlert = new ArrayList<>(List.of());
        for (FireStations fireStaion : fireStationsList) {
            if (Objects.equals(num, fireStaion.getStation())) {
                String addressFireStation = fireStaion.getAddress();
                for (Persons person : personsList) {
                    if (Objects.equals(person.getAddress(), addressFireStation)) {
                        personsAlert.add(person);
                    }
                }
            }
        }
        return personsAlert;
    }

    /**
     * Retourne la liste des num de tels des résidents par caserne
     */
    public List<PersonPhoneDTO> getAllPhonePersonsByFireStation(String num) throws Exception {
        List<Persons> personsList = initPersonsList();
        List<FireStations> fireStationsList = initFireSationList();
        List<PersonPhoneDTO> listPhone = new ArrayList<>(List.of());
        for (FireStations fireStation : fireStationsList) {
            if (Objects.equals(num, fireStation.getStation())) {
                String addressFireStation = fireStation.getAddress();
                for (Persons person : personsList) {
                    if (Objects.equals(person.getAddress(), addressFireStation)) {
                        PersonPhoneDTO personPhone = new PersonPhoneDTO();
                        personPhone.setPhone(person.getPhone());
                        listPhone.add(personPhone);
                    }
                }
            }
        }
        return listPhone;
    }

    /**
     * Retourne la liste de tous les membres du foyer et quelle caserne la dessert. List : nom, prenom, numTel, age, caserne de desserte, medical de chaque personne du foyer.
     */
    public List<PersonWithMedicalDTO> getAllHouseByStation(String address) throws Exception {
        CalculateAge calculateAge =new CalculateAge();
        List<PersonWithMedicalDTO> personByHouse = new ArrayList<>();
        List<Persons> personList = initPersonsList();
        List<FireStations> fireStationsList = initFireSationList();
        List<MedicalRecords> medicalRecordsList = initMedicalRecordsList();
        for (Persons person : personList) {
            if (!person.getAddress().equals(address)) continue;
            PersonWithMedicalDTO personInHouse = new PersonWithMedicalDTO();
            personInHouse.setPhone(person.getPhone());
            personInHouse.setLastname(person.getLastName());
            personInHouse.setFirstname(person.getFirstName());
            for (FireStations fireStations : fireStationsList) {
                if (person.getAddress().equals(fireStations.getAddress())) {
                    personInHouse.setFireStation(fireStations.getStation());
                }
            }
            for (MedicalRecords medicalRecords : medicalRecordsList) {
                MedicalRecordsDTO medicalRecordsDTO = new MedicalRecordsDTO();
                if ((person.getLastName().equals(medicalRecords.getLastName()) && (person.getFirstName().equals(medicalRecords.getFirstName())))) {
                    medicalRecordsDTO.setMedications(medicalRecords.getMedications());
                    medicalRecordsDTO.setAllergies(medicalRecords.getAllergies());
                    personInHouse.setMedical(medicalRecordsDTO);
                    String birthday = medicalRecords.getBirthdate();
                    int age = calculateAge.calculateAge(birthday);
                    personInHouse.setAge(age);
                }
            }
            personByHouse.add(personInHouse);
        }
        return personByHouse;
    }

    public FireStations create(FireStations fireStations) {
        return null;
    }

    public FireStations update(FireStations fireStations) {
        return null;
    }

    public void delete(String address, String station) {
    }

}
