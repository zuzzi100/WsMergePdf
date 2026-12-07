package com.mgsoft.mergepdf.DTO;

import java.util.List;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record UnisciPdfRequest( @NotEmpty(message = "La lista degli ID non può essere vuota")
List<@NotNull Integer> ids) {

}
