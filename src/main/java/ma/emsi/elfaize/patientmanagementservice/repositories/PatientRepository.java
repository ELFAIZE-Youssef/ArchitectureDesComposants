package ma.emsi.elfaize.patientmanagementservice.repositories;

import ma.emsi.elfaize.patientmanagementservice.entites.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient,Long> {
}
