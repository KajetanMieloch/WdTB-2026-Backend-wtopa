package pl.wsb.wtopa.runtime.application;

/** Reguła biznesowa: uczestnik ma najwyżej jeden wynik w danym przebiegu (409). */
public class ResultAlreadyExistsException extends RuntimeException {

    public ResultAlreadyExistsException(Long userId, Long scenarioRunId) {
        super("Użytkownik " + userId + " ma już wynik w przebiegu " + scenarioRunId);
    }
}
