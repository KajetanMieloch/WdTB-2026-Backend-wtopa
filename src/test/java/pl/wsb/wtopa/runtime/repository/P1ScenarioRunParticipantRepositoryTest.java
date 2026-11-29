package pl.wsb.wtopa.runtime.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import pl.wsb.wtopa.runtime.entity.ScenarioRunParticipant;

@DataJpaTest
class P1ScenarioRunParticipantRepositoryTest {

    @Autowired
    private ScenarioRunParticipantRepository participants;

    @Test
    @DisplayName("P1 Jakie wyniki w przebiegach scenariuszy osiągnął użytkownik o podanym nazwisku? Od największej liczby punktów.")
    void p1ResultsOfUserBySurname() {
        // w data.sql Szydłowski ma 3 udziały, wstawione w kolejności 8, 5, 11: test sprawdza więc też sortowanie
        List<ScenarioRunParticipant> found = participants.findByUser_SurnameOrderByPointsDesc("Szydłowski");

        assertThat(found)
                .extracting(ScenarioRunParticipant::getPoints)
                .containsExactly(11, 8, 5);

        // nikt takiego nie ma
        assertThat(participants.findByUser_SurnameOrderByPointsDesc("Nieistniejący")).isEmpty();
    }
}