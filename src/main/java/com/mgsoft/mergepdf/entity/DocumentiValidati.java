package com.mgsoft.mergepdf.entity;

import java.time.LocalDateTime;
import java.util.Optional;



import org.hibernate.annotations.Nationalized;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


@Entity
@Table(name = "DOCUMENTI_VALIDATI")
@Data
public class DocumentiValidati {

	@Id
	@Column(name = "ID")
	private Integer id;

	@Column(name = "TIPOLOGIA")
	@Nationalized
	private String tipologia;

	@Column(name = "IDENTIFICATIVO_REFERTO")
	private Integer identificativoReferto;

	@Column(name = "REFERTO_NON_FIRMATO")
	private byte[] refertoNonFirmato;

	@Column(name = "REFERTO_CDA")
	private byte[] refertoCDA;
	
	@Column(name = "REFERTO_FIRMATO")
	private byte[] refertoFirmato;

	@Column(name = "UTENTE")
	@Nationalized
	private String utente;

	@Column(name = "DATA")
	private LocalDateTime data;

	@Column(name = "ESITO")
	@Nationalized
	private String esito;

	@Column(name = "FIRMATO_DA")
	@Nationalized
	private String firmatoDa;

	@Column(name = "FIRMA")
	@Nationalized
	private String firma;

	@Column(name = "II_FIRMA")
	@Nationalized
	private String firma2;

	@Column(name = "II_DATA")
	private LocalDateTime data2;

	@Column(name = "II_FIRMATO_DA")
	@Nationalized
	private String firmatoDa2;


}
