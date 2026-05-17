package fr.omnilog.omnibase_api.agence.utils;

import fr.omnilog.omnibase_api.agence.dto.AgencyCreateDto;
import fr.omnilog.omnibase_api.agence.entity.Agency;
import fr.omnilog.omnibase_api.agence.repository.AgencyRepository;
import fr.omnilog.omnibase_api.exceptions.custom_exception.ExistingDataException;
import fr.omnilog.omnibase_api.exceptions.custom_exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
 public class AgencyValidation {

     private final AgencyRepository agencyRepository;

     // Injection via le constructeur
     public void checkIfNameAndAddressAgencyFieldsExist(AgencyCreateDto agencyCreateDto) {
         checkIfNameExists(agencyCreateDto);

         Agency existingAgency = agencyRepository.findByNameAndAddress(agencyCreateDto.name(), agencyCreateDto.address());
         if (existingAgency != null && (agencyCreateDto.id() == null || !agencyCreateDto.id().equals(existingAgency.getId()))) {
             String defaultMessage = "Cette agence -> " + agencyCreateDto.name() + " est déjà liée à cette addresse: "+agencyCreateDto.address()+" dans le SI";
             throw new ExistingDataException(defaultMessage);
         }
     }

     private void checkIfNameExists(AgencyCreateDto agencyCreateDto) {
         String defaultMessage = "Cette agence -> " + agencyCreateDto.name() + " existe déjà dans le SI";
         Agency existingAgencyName = agencyRepository.findByName(agencyCreateDto.name());
         if (existingAgencyName != null) {
             throw new ExistingDataException(defaultMessage);
         }
     }

     public Agency checkIfIdAgencyFieldsNotExist(Long id) {
         String defaultMessage = "Cet ID agence -> " + id + " est innexistant dans le SI";
         return agencyRepository.findById(id).orElseThrow(() -> new NotFoundException(defaultMessage));
     }

}