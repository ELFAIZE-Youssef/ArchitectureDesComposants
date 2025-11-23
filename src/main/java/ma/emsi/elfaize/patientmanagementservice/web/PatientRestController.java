package ma.emsi.elfaize.patientmanagementservice.web;

import lombok.AllArgsConstructor;
import ma.emsi.elfaize.patientmanagementservice.entites.Patient;
import ma.emsi.elfaize.patientmanagementservice.repositories.PatientRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
public class PatientRestController {

    private final PatientRepository patientRepository;

    // 🔹 Récupérer la liste de tous les patients
    @GetMapping("/patients")
    public List<Patient> patientList() {
        return patientRepository.findAll();
    }

    // 🔹 Récupérer un patient par son ID
    @GetMapping("/patients/{id}")
    public Patient patientById(@PathVariable Long id) {
        return patientRepository.findById(id).get();
    }

    // 🔹 Enregistrer un nouveau patient
    @PostMapping("/patients")
    public Patient savePatient(@RequestBody Patient patient) {
        patientRepository.save(patient);
        return patient;
    }
}
