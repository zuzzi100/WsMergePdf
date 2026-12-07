package com.mgsoft.mergepdf.Exception;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class RestExceptionHandler {

    @ExceptionHandler(DocumentoNonTrovatoException.class)
    public ResponseEntity<Map<String, String>> documentoNonTrovato(
            DocumentoNonTrovatoException exception
    ) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of(
                        "errore",
                        exception.getMessage()
                ));
    }

    @ExceptionHandler(PdfNonValidoException.class)
    public ResponseEntity<Map<String, String>> pdfNonValido(
            PdfNonValidoException exception
    ) {
        return ResponseEntity
                .unprocessableEntity()
                .body(Map.of(
                        "errore",
                        exception.getMessage()
                ));
    }

    @ExceptionHandler(PdfElaborazioneException.class)
    public ResponseEntity<Map<String, String>> erroreElaborazione(
            PdfElaborazioneException exception
    ) {
        return ResponseEntity
                .internalServerError()
                .body(Map.of(
                        "errore",
                        exception.getMessage()
                ));
    }
}
