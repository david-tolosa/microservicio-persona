package co.com.pragma.jpa.repository;

import co.com.pragma.jpa.entity.PersonaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonaDataRepository extends JpaRepository<PersonaEntity, Long> {
}
