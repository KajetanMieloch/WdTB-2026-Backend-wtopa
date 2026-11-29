package pl.wsb.wtopa.runtime.repository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

@DataJpaTest
class P3ScenarioRunParticipantRepositoryTest {

    @Autowired
    private ScenarioRunParticipantRepository participants;

    @Test
    @DisplayName("P3 Ranking uczestników: imię i nazwisko, liczba udziałów i suma punktów, od największej sumy.")
    void p3ParticipantRanking() {
        // data.sql: Paweł 8+5+11=24 (3), Kajetan 12+9=21 (2), Majetan 4 (1)
        List<UserRanking> ranking = participants.ranking();

        assertThat(ranking).hasSize(3);
        assertThat(ranking)
                .extracting(UserRanking::getName, UserRanking::getSurname, UserRanking::getRuns, UserRanking::getTotalPoints)
                .containsExactly(
                        tuple("Paweł", "Szydłowski", 3L, 24L),
                        tuple("Kajetan", "Mieloch", 2L, 21L),
                        tuple("Majetan", "Kieloch", 1L, 4L));
    }
}