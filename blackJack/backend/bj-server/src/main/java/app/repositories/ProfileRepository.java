package app.repositories;

import app.models.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfileRepository extends JpaRepository<Profile, Long> {
    // Voeg eventueel hier aangepaste query-methoden toe indien nodig

    Profile deleteById(long id);
    Profile findByEmail(String email);

   Profile save(Profile profile);
}