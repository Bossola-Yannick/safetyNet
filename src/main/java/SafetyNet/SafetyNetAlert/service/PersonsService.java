package SafetyNet.SafetyNetAlert.service;

import SafetyNet.SafetyNetAlert.dto.PersonDeleteDTO;
import SafetyNet.SafetyNetAlert.dto.PersonUpdateDTO;
import SafetyNet.SafetyNetAlert.model.Persons;
import SafetyNet.SafetyNetAlert.utils.DataJson;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PersonsService {

    DataJson data = new DataJson();

    /**
     * Liste des habitants vivant à l'adresse ainsi que le numero de caserne, liste : nom, numero de tel, age et medical de chaque personne.
     */
    public List<Persons> getAllPersonsByAddress(String address) {
        return null;
    }

    /**
     * Liste de tous les enfants (-18ans) vivant à l'adresse. Liste : nom, prénom de chaque enfant + liste des autres membres du foyer
     */
    public List<Persons> getAllChildByAdress(String address) {
        return null;
    }

    /**
     * Retour nom, adresse, age, email  et medical ?????????
     */
    public List<Persons> getAllPersonInfo(String firstname, String lastname) {
        return null;
    }

    /**
     * Retour des adresses mail de toute personne dans la ville
     */
    public List<String> getAllPersonsEmailByCity(String city) {
        return null;
    }

    public Persons create(Persons person) {
        return null;
    }

    /**
     * Mise à jour des personnes nom et prenom ne peuvent pas être changé
     */
    public PersonUpdateDTO updatePerson(PersonUpdateDTO person) {
        return null;

    }

    public void delete(PersonDeleteDTO person) {
    }
}