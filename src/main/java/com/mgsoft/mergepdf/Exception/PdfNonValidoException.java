package com.mgsoft.mergepdf.Exception;

public class PdfNonValidoException
extends RuntimeException {

public PdfNonValidoException(String message) {
super(message);
}

public PdfNonValidoException(
    String message,
    Throwable cause
) {
super(message, cause);
}
}
