package fr.omnilog.omnibase_api.agence.service;

import fr.omnilog.omnibase_api.agence.dto.AgencyCreateDto;
import fr.omnilog.omnibase_api.agence.dto.GetAgencyDto;
import fr.omnilog.omnibase_api.agence.entity.Agency;
import fr.omnilog.omnibase_api.agence.mapper.AgencyMapper;
import fr.omnilog.omnibase_api.agence.repository.AgencyRepository;
import fr.omnilog.omnibase_api.agence.utils.AgencyRequiredFields;
import fr.omnilog.omnibase_api.agence.utils.AgencyValidation;
import fr.omnilog.omnibase_api.exceptions.custom_exception.BadRequestException;
import fr.omnilog.omnibase_api.exceptions.custom_exception.ExistingDataException;
import fr.omnilog.omnibase_api.exceptions.custom_exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AgencyService {
    private final AgencyRepository agencyRepository;
    private final AgencyRequiredFields agencyRequiredFields;
    private final AgencyValidation agencyValidation;
    public List<GetAgencyDto> findAll(){
        return this.agencyRepository.findAll().stream().map(AgencyMapper::agencyToDto).toList();
    }

    @Transactional(rollbackFor = {NotFoundException.class, BadRequestException.class, ExistingDataException.class})
    public GetAgencyDto create(AgencyCreateDto agencyCreateDto){
        agencyRequiredFields.validateRequiredAgencyFields(agencyCreateDto);
        agencyValidation.checkIfNameAndAddressAgencyFieldsExist(agencyCreateDto);
        Agency agency = AgencyMapper.dtoToAgency(agencyCreateDto);
        agency.setCreatedAt(LocalDate.now());
        // save in BD
        Agency agencySaved = agencyRepository.save(agency);
        return AgencyMapper.agencyToDto(agencySaved);
    }

    @Transactional(rollbackFor = {NotFoundException.class, BadRequestException.class, ExistingDataException.class})
    public GetAgencyDto update(AgencyCreateDto agencyCreateDto){
        Agency existingAgency = agencyValidation.checkIfIdAgencyFieldsNotExist(agencyCreateDto.id());
        agencyValidation.checkIfNameAndAddressAgencyFieldsExist(agencyCreateDto);
        existingAgency.setName(agencyCreateDto.name());
        existingAgency.setAddress(agencyCreateDto.address());
        existingAgency.setPortable(agencyCreateDto.portable());
        existingAgency.setUpdatedAt(LocalDate.now());
        // update in BD
        Agency agencySaved = this.agencyRepository.save(existingAgency);
        return AgencyMapper.agencyToDto(agencySaved);
    }

    @Transactional(rollbackFor = { BadRequestException.class})
    public void  deleteById(Long id) {
        Agency existingAgency = agencyValidation.checkIfIdAgencyFieldsNotExist(id);
        // suppression in BD
        agencyRepository.delete(existingAgency);
    }
}
