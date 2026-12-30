package pl.wsb.wtopa.runtime.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import pl.wsb.wtopa.runtime.entity.ScenarioRunParticipant;

public interface ScenarioRunParticipantRepository extends JpaRepository<ScenarioRunParticipant, Long> {

    /**
     * P1: wyniki użytkownika o podanym nazwisku w przebiegach scenariuszy, od
     * największej liczby punktów.
     */
    List<ScenarioRunParticipant> findByUser_SurnameOrderByPointsDesc(String surname);

    /**
     * P2: udziały w przebiegach jednej osoby, po emailu wyszukujemy usera
     * .
     */
    List<ScenarioRunParticipant> findByUser_Email(String email);

    /**
     * P3: ranking uczestników: imię i nazwisko, liczba udziałów w przebiegach i
     * suma punktów, od największej sumy.
     */
    @Query("""
            select u.name as name, u.surname as surname, count(p) as runs, sum(p.points) as totalPoints
            from ScenarioRunParticipant p join p.user u
            group by u.id, u.name, u.surname
            order by sum(p.points) desc
            """)
    List<UserRanking> ranking();

    /** LAB 05: czy ten użytkownik ma już wynik w tym przebiegu (reguła przy dodawaniu). */
    boolean existsByScenarioRun_IdAndUser_Id(Long scenarioRunId, Long userId);
}