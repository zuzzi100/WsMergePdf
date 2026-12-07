package com.mgsoft.mergepdf.Controller;

import java.nio.charset.StandardCharsets;

import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mgsoft.mergepdf.DTO.UnisciPdfRequest;
import com.mgsoft.mergepdf.Service.DocumentiVaidatiPdfService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/documenti")
public class DocumentiValidatiController {

	 private final DocumentiVaidatiPdfService documentoPdfService;

	    public DocumentiValidatiController(
	            DocumentiVaidatiPdfService documentoPdfService
	    ) {
	        this.documentoPdfService = documentoPdfService;
	    }

	    @PostMapping(
	            value = "/unisci-pdf",
	            consumes = MediaType.APPLICATION_JSON_VALUE,
	            produces = MediaType.APPLICATION_PDF_VALUE
	    )
	    public ResponseEntity<byte[]> unisciPdf(
	            @Valid @RequestBody UnisciPdfRequest request
	    ) {

	        byte[] pdf = documentoPdfService.unisciPdf(
	                request.ids()
	        );

	        String nomeFile = "documento-unificato.pdf";

	        ContentDisposition contentDisposition =
	                ContentDisposition.attachment()
	                        .filename(
	                                nomeFile
	                        )
	                        .build();

	        return ResponseEntity.ok()
	                .contentType(MediaType.APPLICATION_PDF)
	                .contentLength(pdf.length)
	                .header(
	                        HttpHeaders.CONTENT_DISPOSITION,
	                        contentDisposition.toString()
	                )
	                .body(pdf);
	    }
	}

