package com.mgsoft.mergepdf.Service;

import java.io.ByteArrayOutputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.function.Function;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.multipdf.PDFMergerUtility;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mgsoft.mergepdf.Exception.DocumentoNonTrovatoException;
import com.mgsoft.mergepdf.Exception.PdfElaborazioneException;
import com.mgsoft.mergepdf.Exception.PdfNonValidoException;
import com.mgsoft.mergepdf.Repository.DocumentiValidatiRepository;
import com.mgsoft.mergepdf.entity.DocumentiValidati;

import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.multipdf.PDFMergerUtility;

@Service
public class DocumentiVaidatiPdfService {

	 private final DocumentiValidatiRepository documentoRepository;

	    public DocumentiVaidatiPdfService(DocumentiValidatiRepository documentoRepository) {
	        this.documentoRepository = documentoRepository;
	    }

	    @Transactional(readOnly = true)
	    public byte[] unisciPdf(List<Integer> ids) {

	        if (ids == null || ids.isEmpty()) {
	            throw new IllegalArgumentException(
	                    "La lista degli ID non può essere vuota"
	            );
	        }

	        /*
	         * Recupero una sola volta ogni documento.
	         * LinkedHashSet elimina eventuali ID duplicati nella query DB,
	         * mantenendo l'ordine di inserimento.
	         */
	        List<Integer> idsUnivoci = new ArrayList<>(
	                new LinkedHashSet<>(ids)
	        );

	        List<DocumentiValidati> documentiTrovati =
	                documentoRepository.findAllById(idsUnivoci);

	        Map<Integer, DocumentiValidati> documentiPerId =
	                documentiTrovati.stream()
	                        .collect(Collectors.toMap(
	                                DocumentiValidati::getId,
	                                Function.identity()
	                        ));

	        verificaDocumentiMancanti(idsUnivoci, documentiPerId);

	        PDFMergerUtility merger = new PDFMergerUtility();

	        try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {

	            for (Integer id : ids) {

	                DocumentiValidati documento = documentiPerId.get(id);

	                byte[] contenuto = documento.getRefertoFirmato();

	                if (contenuto == null || contenuto.length == 0) {
	                    throw new IllegalArgumentException(
	                            "Il documento con ID " + id + " è vuoto"
	                    );
	                }

	                merger.addSource(
	                        new RandomAccessReadBuffer(contenuto)
	                );
	            }

	            merger.setDestinationStream(outputStream);

	            merger.mergeDocuments(
	                    IOUtils.createMemoryOnlyStreamCache()
	            );

	            return outputStream.toByteArray();
	        
	        } catch (IOException exception) {
	            throw new PdfElaborazioneException(
	                    "Errore durante la generazione del PDF unificato",
	                    exception
	            );
	        }
	    }

	    private void verificaDocumentiMancanti(
	            List<Integer> ids,
	            Map<Integer, DocumentiValidati> documentiPerId
	    ) {
	        List<Integer> idsMancanti = ids.stream()
	                .filter(id -> !documentiPerId.containsKey(id))
	                .toList();

	        if (!idsMancanti.isEmpty()) {
	            throw new DocumentoNonTrovatoException(
	                    "Documenti non trovati per gli ID: " + idsMancanti
	            );
	        }
	    }

	    private void verificaPdf(
	            DocumentiValidati documento,
	            byte[] contenuto
	    ) {
	        if (contenuto == null || contenuto.length == 0) {
	            throw new PdfNonValidoException(
	                    "Il documento con ID "
	                            + documento.getId()
	                            + " è vuoto"
	            );
	        }

	        try (var pdf = Loader.loadPDF(contenuto)) {

	            if (pdf.getNumberOfPages() == 0) {
	                throw new PdfNonValidoException(
	                        "Il documento con ID "
	                                + documento.getId()
	                                + " non contiene pagine"
	                );
	            }

	        } catch (IOException exception) {
	            throw new PdfNonValidoException(
	                    "Il documento con ID "
	                            + documento.getId()
	                            + " non è un PDF valido",
	                    exception
	            );
	        }
	    }
	}
