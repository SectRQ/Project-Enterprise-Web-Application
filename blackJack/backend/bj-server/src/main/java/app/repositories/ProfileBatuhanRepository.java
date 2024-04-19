package app.repositories;

import app.models.Account;
import app.models.ProfileBatuhan;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Transactional
@Repository
@Primary
public class ProfileBatuhanRepository implements EntityRepository<ProfileBatuhan> {

    @PersistenceContext
    protected EntityManager entityManager;

    //    @Override
//    public List<ProfileBatuhan> findAll() {
//        TypedQuery<ProfileBatuhan> query = entityManager.createQuery("select p from ProfileBatuhan p", ProfileBatuhan.class);
//        return query.getResultList();
//    }
//    @Transactional
//    public List<Object[]> findAll() {
//        String queryStr = "SELECT a.id, a.displayName, a.email,p.credits, p.matchesWon, p.totalGamesPlayed, p.id, p.age," +
//                " p.country, p.email, p.name " +
//                "FROM Account a " +
//                "INNER JOIN ProfileBatuhan p ON a.id = p.id";
//        TypedQuery<Object[]> query = entityManager.createQuery(queryStr, Object[].class);
//        return query.getResultList();
//    }
//    @Transactional
//    public List<Object[]> findAllJoined() {
//        String queryStr = "SELECT \n" +
//                "    A.id,\n" +
//                "    A.displayName,\n" +
//                "    A.email,\n" +
//                "    P.credits,\n" +
//                "    P.matchesWon,\n" +
//                "    P.totalGamesPlayed,\n" +
//                "P.profilePicture,\n" +
//                "p.age,\n" +
//                "p.country\n" +
//                "FROM \n" +
//                "    Account A\n" +
//                "LEFT JOIN \n" +
//                "    ProfileBatuhan P ON A.email = P.email\n";
//        TypedQuery<Object[]> query = entityManager.createQuery(queryStr, Object[].class);
//        return query.getResultList();
//    }
//    @Transactional
//    public void updateProfileBatuhanFromJoined() {
//        List<Object[]> joinedData = findAllJoined();
//
//        for (Object[] row : joinedData) {
//            Long id = (Long) row[0];
//            String displayName = (String) row[1];
//            String email = (String) row[2];
//            double credits = (double) row[3];
//            int matchesWon = (int) row[4];
//            int totalGamesPlayed = (int) row[5];
//            String profilePicture = (String) row[6];
//            String age = (String) row[7];
//            String country = (String) row[8];
//
//            ProfileBatuhan profileBatuhan = findById(id);
//            if (profileBatuhan != null) {
////                profileBatuhan.setName(displayName);
////                profileBatuhan.setEmail(email);
//                profileBatuhan.setCredits(credits);
//                profileBatuhan.setMatchesWon(matchesWon);
//                profileBatuhan.setTotalGamesPlayed(totalGamesPlayed);
//                profileBatuhan.setProfilePicture(profilePicture);
//                profileBatuhan.setAge(age);
//                profileBatuhan.setCountry(country);
//
//                save(profileBatuhan);
//            }
//        }
//    }

//    @Override
//    public List<ProfileBatuhan> findAll() {
//        TypedQuery<ProfileBatuhan> query = entityManager.createQuery("SELECT p FROM ProfileBatuhan p", ProfileBatuhan.class);
//        return query.getResultList();
//    }


    @Override
    public List<ProfileBatuhan> findAll() {
        TypedQuery<Account> query = entityManager.createQuery("SELECT a FROM Account a", Account.class);
        List<Account> accounts = query.getResultList();
        List<ProfileBatuhan> profileBatuhanList = new ArrayList<>();
        for (Account account : accounts) {
            profileBatuhanList.add(account.getProfileBatuhan());
        }
        return profileBatuhanList;
    }

    @Override
    public ProfileBatuhan findById(long id) {
        return entityManager.find(ProfileBatuhan.class, id);
    }

    @Override
    public ProfileBatuhan deleteByid(long id) {
        ProfileBatuhan profileBatuhan = findById(id);
        if (profileBatuhan != null) {
            entityManager.remove(profileBatuhan);
        }
        return profileBatuhan;
    }

    @Override
    public ProfileBatuhan save(ProfileBatuhan profileBatuhan) {
        return entityManager.merge(profileBatuhan);
    }

    @Override
    public List<ProfileBatuhan> findByQuery(String jpqlName, Object... params) {
        TypedQuery<ProfileBatuhan> query = entityManager.createNamedQuery(jpqlName, ProfileBatuhan.class);
        for (int i = 0; i < params.length; i++) {
            query.setParameter(i + 1, params[i]);
        }
        return query.getResultList();
    }
}