package SafetyNet.SafetyNetAlert.controller;

import SafetyNet.SafetyNetAlert.dto.PersonPhoneDTO;
import SafetyNet.SafetyNetAlert.dto.PersonWithMedicalDTO;
import SafetyNet.SafetyNetAlert.model.FireStations;
import SafetyNet.SafetyNetAlert.model.Persons;
import SafetyNet.SafetyNetAlert.service.FireStationsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class FireStationsController {

    @Autowired
    FireStationsService fireStationsService;

    @GetMapping("/firestation")
    public List<Persons> getAllPersonsByFireStation(@RequestParam(name = "station_number") String num) throws Exception {
        return fireStationsService.getAllPersonByFireStation(num);
    }

    @GetMapping("/phoneAlert")
    public List<PersonPhoneDTO> getAllPhonePersonsByFireStation(@RequestParam(name = "firestation") String num) throws Exception {
        return fireStationsService.getAllPhonePersonsByFireStation(num);
    }

    @GetMapping("/station")
    public List<PersonWithMedicalDTO> getAllHouseByStation(@RequestParam(name = "address") String address) throws Exception{
        return fireStationsService.getAllHouseByStation(address);
    }

    @PostMapping("/firestation/add")
    public FireStations createFireStation(FireStations fireStations){
        return fireStationsService.create(fireStations);
    }

    @PutMapping("/firestation/update")
    public FireStations updateFireStation(FireStations fireStations){
        return fireStationsService.update(fireStations);
    }

    @DeleteMapping("/firestation/delete")
    public void deleteFireStation(@RequestParam(name = "address") String address, @RequestParam(name = "station") String station){
        fireStationsService.delete(address, station);
    }


}
