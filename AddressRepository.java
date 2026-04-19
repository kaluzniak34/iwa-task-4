package pl.lodz.p.edu.springbootjsp_2026.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.lodz.p.edu.springbootjsp_2026.model.Address;

import java.util.Optional;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long>{
    Optional<Address> findById(long id);
}
