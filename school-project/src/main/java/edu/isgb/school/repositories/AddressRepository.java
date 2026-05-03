package edu.isgb.school.repositories;

import edu.isgb.school.entities.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for Address entity.
 * Address is always saved via cascading from Student,
 * but this repository allows direct access if needed.
 */
@Repository
public interface AddressRepository extends JpaRepository<Address, Integer> {
}
