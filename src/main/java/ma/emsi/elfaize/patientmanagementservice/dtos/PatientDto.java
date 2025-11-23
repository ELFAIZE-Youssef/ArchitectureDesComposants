package ma.emsi.elfaize.patientmanagementservice.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO pour transférer les données du patient sans exposer l'entité JPA.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PatientDto {
    private Long id;
    private String name;
    private String email;
    private String descriptionDiagnostic;
}