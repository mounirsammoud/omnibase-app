package fr.omnilog.omnibase_api.adresse.mapper;

import fr.omnilog.omnibase_api.adresse.dto.AddressDto;
import fr.omnilog.omnibase_api.adresse.entity.Address;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class AddressMapper {

    public AddressDto toDto(Address entity)  {
        if (entity == null) {
            return null;
        }

        AddressDto addressDto = new AddressDto();
        addressDto.setId(entity.getId());
        addressDto.setCity(entity.getCity());
        addressDto.setStreet(entity.getStreet());
        addressDto.setZipCode(entity.getZipCode());
        return addressDto;
    }

    public List<AddressDto> toDtos(List<Address> entities) {
        if (entities == null) {
            return null;
        }
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }

    public Address toEntity(AddressDto dto) {
        if (dto == null) {
            return null;
        }
        Address address = new Address();
        address.setId(dto.getId());
        address.setCity(dto.getCity());
        address.setStreet(dto.getStreet());
        address.setZipCode(dto.getZipCode());
        return address;
    }


}
