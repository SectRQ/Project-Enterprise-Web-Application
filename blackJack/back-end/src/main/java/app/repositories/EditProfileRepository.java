package app.repositories;

import app.models.EditProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EditProfileRepository extends JpaRepository<EditProfile, Long> {
    // Voeg eventueel hier aangepaste query-methoden toe indien nodig
}
