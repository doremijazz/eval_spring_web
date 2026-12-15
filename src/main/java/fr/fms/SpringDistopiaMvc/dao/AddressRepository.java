package fr.fms.SpringDistopiaMvc.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import fr.fms.SpringDistopiaMvc.entities.Address;

public interface AddressRepository 
        extends JpaRepository<Address, Long> {

}
