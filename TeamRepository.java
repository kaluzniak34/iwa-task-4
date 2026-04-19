package pl.lodz.p.edu.springbootjsp_2026.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.lodz.p.edu.springbootjsp_2026.model.Team;

import java.util.Optional;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long>{
    Optional<Team> findById(long id);
}
