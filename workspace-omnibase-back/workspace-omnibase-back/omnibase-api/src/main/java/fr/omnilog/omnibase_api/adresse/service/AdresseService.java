package fr.omnilog.omnibase_api.adresse.service;

import fr.omnilog.omnibase_api.adresse.dto.AddressDto;
import fr.omnilog.omnibase_api.adresse.entity.Address;
import fr.omnilog.omnibase_api.adresse.mapper.AddressMapper;
import fr.omnilog.omnibase_api.adresse.repository.AddressRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdresseService {
    private final AddressRepository addressRepository;

    private final AddressMapper addressMapper;
    public List<AddressDto> findAll() {
        List<Address> existingListEvent = this.addressRepository.findAll();
        return addressMapper.toDtos(existingListEvent);
    }

    public Address getById(Long id) {
        return this.addressRepository.findById(id).orElse(null);
    }

    public Address createAddress(Address address) {
        return this.addressRepository.save(address);
    }

    public List<Address> findAllByClientId(Long id) {
        return this.addressRepository.findAllByClientId(id);
    }
}
