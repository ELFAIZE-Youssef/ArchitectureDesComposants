package ma.emsi.elfaize.patientmanagementservice.web;

import lombok.AllArgsConstructor;
import ma.emsi.elfaize.patientmanagementservice.dtos.PatientDto;
import ma.emsi.elfaize.patientmanagementservice.entites.Patient;
import ma.emsi.elfaize.patientmanagementservice.mapper.PatientMapper;
import ma.emsi.elfaize.patientmanagementservice.repositories.PatientRepository;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@AllArgsConstructor
public class PatientGraphQlController {

    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;

    // Méthode pour récupérer tous les patients
    @QueryMapping
    public List<Patient> allPatients() {
        return patientRepository.findAll();
    }

    // Méthode pour récupérer un patient par ID
    @QueryMapping
    public Patient patientById(@Argument Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        String.format("Patient %s not found", id)
                ));
    }

    // Mutation : sauvegarder un patient
    @MutationMapping
    public Patient savePatient(@Argument PatientDto patient) {
        Patient entity = patientMapper.fromPatientDtoToPatientEntity(patient);
        return patientRepository.save(entity);
    }
}
