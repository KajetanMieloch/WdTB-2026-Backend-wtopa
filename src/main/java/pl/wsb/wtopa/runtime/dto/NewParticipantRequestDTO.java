package pl.wsb.wtopa.runtime.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

/** DTO żądania: dane nowego wyniku od klienta. Złe dane: 400, zanim ruszy serwis. */
public class NewParticipantRequestDTO {

    @NotNull
    private Long scenarioRunId;
    @NotNull
    private Long userId;
    @NotNull
    @PositiveOrZero
    private Integer points;
    @NotNull
    @PositiveOrZero
    private Integer errors;
    @NotNull
    @Positive
    private Integer averageTimeSeconds;

    public Long getScenarioRunId() { return scenarioRunId; }

    public void setScenarioRunId(Long scenarioRunId) { this.scenarioRunId = scenarioRunId; }

    public Long getUserId() { return userId; }

    public void setUserId(Long userId) { this.userId = userId; }

    public Integer getPoints() { return points; }

    public void setPoints(Integer points) { this.points = points; }

    public Integer getErrors() { return errors; }

    public void setErrors(Integer errors) { this.errors = errors; }

    public Integer getAverageTimeSeconds() { return averageTimeSeconds; }

    public void setAverageTimeSeconds(Integer averageTimeSeconds) { this.averageTimeSeconds = averageTimeSeconds; }
}
