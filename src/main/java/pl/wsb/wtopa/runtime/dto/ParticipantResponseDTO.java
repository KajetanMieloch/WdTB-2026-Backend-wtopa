package pl.wsb.wtopa.runtime.dto;

import pl.wsb.wtopa.runtime.entity.ScenarioRunParticipant;

/** DTO odpowiedzi: wynik jednego uczestnika w jednym przebiegu scenariusza. */
public class ParticipantResponseDTO {

    private final Long id;
    private final Long scenarioRunId;
    private final String user;
    private final int points;
    private final int errors;
    private final int averageTimeSeconds;

    public ParticipantResponseDTO(Long id, Long scenarioRunId, String user, int points, int errors, int averageTimeSeconds) {
        this.id = id;
        this.scenarioRunId = scenarioRunId;
        this.user = user;
        this.points = points;
        this.errors = errors;
        this.averageTimeSeconds = averageTimeSeconds;
    }

    // mapowanie encja -> DTO w jednym miejscu; woła je serwis
    public static ParticipantResponseDTO from(ScenarioRunParticipant p) {
        return new ParticipantResponseDTO(p.getId(), p.getScenarioRun().getId(),
                p.getUser().getName() + " " + p.getUser().getSurname(),
                p.getPoints(), p.getErrors(), p.getAverageTimeSeconds());
    }

    public Long getId() { return id; }

    public Long getScenarioRunId() { return scenarioRunId; }

    public String getUser() { return user; }

    public int getPoints() { return points; }

    public int getErrors() { return errors; }

    public int getAverageTimeSeconds() { return averageTimeSeconds; }
}
