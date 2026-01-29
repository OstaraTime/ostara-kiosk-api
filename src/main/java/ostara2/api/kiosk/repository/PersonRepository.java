package ostara2.api.kiosk.repository;

import ostara2.api.kiosk.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface PersonRepository extends JpaRepository<Person, String> {

    @Query("""
        SELECT p FROM Person p
        JOIN FETCH p.dept
        WHERE p.id IN :ids
    """)
    List<Person> findAllByIdInWithDept(List<Integer> ids);


    @Query("""
        SELECT p FROM Person p
        JOIN p.tokens t
        WHERE t.value = :tokenValue
    """)
    Optional<Person> findByToken(String tokenValue);


}
