package pl.wsb.wtopa.runtime.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.wtopa.runtime.dto.*;
import pl.wsb.wtopa.runtime.entity.*;
import pl.wsb.wtopa.runtime.repository.*;
import pl.wsb.wtopa.users.entity.Users;
import pl.wsb.wtopa.users.repository.UsersRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ParticipantService {

    private final ScenarioRunParticipantRepository participants;
    private final ScenarioRunRepository runs;
    private final UsersRepository users;

    public ParticipantService(ScenarioRunParticipantRepository participants, ScenarioRunRepository runs, UsersRepository users) {
        this.participants = participants;
        this.runs = runs;
        this.users = users;
    }

    // lista i dodawanie

    public List<ParticipantResponseDTO> all() {
        return participants.findAll().stream().map(ParticipantResponseDTO::from).toList();
    }

    @Transactional
    public ParticipantResponseDTO add(NewParticipantRequestDTO request) {
        // existsById + getReferenceById: do zapisu wystarczy id przebiegu, nie wczytujemy jego kolumn JSON
        if (!runs.existsById(request.getScenarioRunId())) {
            throw new RelatedNotFoundException("Przebieg", request.getScenarioRunId());
        }
        ScenarioRun run = runs.getReferenceById(request.getScenarioRunId());
        Users user = users.findById(request.getUserId())
                .orElseThrow(() -> new RelatedNotFoundException("Użytkownik", request.getUserId()));
        // reguła biznesowa: jeden wynik uczestnika na przebieg
        if (participants.existsByScenarioRun_IdAndUser_Id(request.getScenarioRunId(), request.getUserId())) {
            throw new ResultAlreadyExistsException(request.getUserId(), request.getScenarioRunId());
        }
        ScenarioRunParticipant saved = participants.save(new ScenarioRunParticipant(run, user,
                request.getPoints(), request.getErrors(), request.getAverageTimeSeconds()));
        return ParticipantResponseDTO.from(saved);
    }

    // jeden wynik i ranking

}
