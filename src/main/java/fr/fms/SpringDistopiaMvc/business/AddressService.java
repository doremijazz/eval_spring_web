package fr.fms.SpringDistopiaMvc.business;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import fr.fms.SpringDistopiaMvc.dao.AddressRepository;
import fr.fms.SpringDistopiaMvc.entities.Address;
import fr.fms.SpringDistopiaMvc.entities.City;

import jakarta.transaction.Transactional;

@Service
public class AddressService {

    private final AddressRepository addressRepository;

    public AddressService(AddressRepository addressRepository) {
        this.addressRepository = addressRepository;
    }

    public List<Address> getAllAddresses() {
        return addressRepository.findAll();
    }

    public Optional<Address> getAddressById(Long id) {
        return addressRepository.findById(id);
    }

    public long countAddresses() {
        return addressRepository.count();
    }

    public Address saveAddress(Address address) {
        return addressRepository.save(address);
    }

    @Transactional
    public boolean deleteAddressById(Long id) {

        if (addressRepository.existsById(id)) {
            addressRepository.deleteById(id);
            return true;
        }

        return false;
    }

    public Optional<Address> updateAddress(
            Long id,
            String street,
            City city) {

        return addressRepository.findById(id)
            .map(existingAddress -> {

                existingAddress.setStreet(street);
                existingAddress.setCity(city);

                return addressRepository.save(existingAddress);
            });
    }
}
