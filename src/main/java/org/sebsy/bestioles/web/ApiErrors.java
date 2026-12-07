package org.sebsy.bestioles.web;

import org.sebsy.bestioles.service.AnimalAdopteException;
import org.sebsy.bestioles.service.AnimalNotFoundException;
import org.sebsy.bestioles.service.EspeceInconnueException;
import org.sebsy.bestioles.service.PersonNotFoundException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.net.URI;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

@RestControllerAdvice
public class ApiErrors extends ResponseEntityExceptionHandler {

    private static final String TYPES = "https://bestioles.sebsy.org/erreurs/";

    @ExceptionHandler(AnimalNotFoundException.class)
    public ProblemDetail animalIntrouvable(AnimalNotFoundException e) {
        return probleme(HttpStatus.NOT_FOUND, "animal-introuvable", "Animal introuvable", e);
    }

    @ExceptionHandler(PersonNotFoundException.class)
    public ProblemDetail personneIntrouvable(PersonNotFoundException e) {
        return probleme(HttpStatus.NOT_FOUND, "personne-introuvable", "Personne introuvable", e);
    }

    @ExceptionHandler(AnimalAdopteException.class)
    public ProblemDetail animalAdopte(AnimalAdopteException e) {
        return probleme(HttpStatus.CONFLICT, "animal-adopte", "Animal adopté", e);
    }

    @ExceptionHandler(EspeceInconnueException.class)
    public ProblemDetail especeInconnue(EspeceInconnueException e) {
        return probleme(HttpStatus.UNPROCESSABLE_CONTENT, "espece-inconnue", "Espèce inconnue", e);
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
            HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        // TreeMap : champs triés, donc le même ordre d'une réponse à l'autre
        Map<String, String> erreurs = new TreeMap<>();
        // tri préalable : un champ peut violer deux contraintes, signalées dans un ordre quelconque
        ex.getBindingResult().getFieldErrors().stream()
                .sorted(Comparator.comparing(e -> String.valueOf(e.getDefaultMessage())))
                .forEach(e -> erreurs.merge(e.getField(), String.valueOf(e.getDefaultMessage()),
                        (a, b) -> a + ", " + b));

        ProblemDetail probleme = ex.getBody();
        probleme.setTitle("Données invalides");
        probleme.setProperty("erreurs", erreurs);
        return handleExceptionInternal(ex, probleme, headers, status, request);
    }

    private ProblemDetail probleme(HttpStatus status, String type, String titre, RuntimeException e) {
        ProblemDetail probleme = ProblemDetail.forStatusAndDetail(status, e.getMessage());
        probleme.setType(URI.create(TYPES + type));
        probleme.setTitle(titre);
        return probleme;
    }
}
