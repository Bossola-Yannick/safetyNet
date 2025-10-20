package SafetyNet.SafetyNetAlert.controller;

import SafetyNet.SafetyNetAlert.dto.PersonDeleteDTO;
import SafetyNet.SafetyNetAlert.dto.PersonUpdateDTO;
import SafetyNet.SafetyNetAlert.model.Persons;
import SafetyNet.SafetyNetAlert.service.PersonsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PersonsController {

    @Autowired
    PersonsService personsService;


    @GetMapping("/childAlert")
    public List<Persons> getAllChildrenByAdress(@RequestParam(name = "address")String address){
        return personsService.getAllChildByAdress(address);
    }

    @GetMapping("/fire")
    public List<Persons> getAllPersonsByAddress(@RequestParam(name ="address") String address){
        return personsService.getAllPersonsByAddress(address);
    }

    @GetMapping("/personInfo")
    public List<Persons> getAllPersonInfo(@RequestParam(name = "firstname")String firstname, @RequestParam(name = "lastname") String lastname){
        return personsService.getAllPersonInfo(firstname,lastname);
    }

    @GetMapping("/communityEmail")
    public List<String> getAllPersonsEmailBycity(@RequestParam(name = "city") String city){
        return personsService.getAllPersonsEmailByCity(city);
    }

    @PostMapping("/person/add")
    public Persons createPerson(Persons person){
        return personsService.create(person);
    }

    @PutMapping("/person/update")
    public PersonUpdateDTO updatePerson(PersonUpdateDTO person){
        return personsService.updatePerson(person);
    }
    @DeleteMapping("/person/delete")
    public void deletePerson(PersonDeleteDTO person){
        personsService.delete(person);
    }
}
