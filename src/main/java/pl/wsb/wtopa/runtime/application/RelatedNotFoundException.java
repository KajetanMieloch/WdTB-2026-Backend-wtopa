package pl.wsb.wtopa.runtime.application;

/** Nie istnieje przebieg albo użytkownik podany przy dodawaniu wyniku (404). */
public class RelatedNotFoundException extends RuntimeException {

    public RelatedNotFoundException(String what, Long id) {
        super(what + " " + id + " nie istnieje");
    }
}
