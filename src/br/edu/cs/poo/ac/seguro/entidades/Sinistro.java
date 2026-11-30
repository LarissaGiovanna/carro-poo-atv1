package br.edu.cs.poo.ac.seguro.entidades;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Sinistro implements Serializable {
    private static final long serialVersionUID = 1L;
    @Getter @Setter
    private String numero;
    @Getter @Setter
    private Veiculo veiculo;
    @Getter @Setter
    private LocalDateTime dataHoraSinistro;
    @Getter @Setter
    private LocalDateTime dataHoraRegistro;
    @Getter @Setter
    private String usuarioRegistro;
    @Getter @Setter
    private BigDecimal valorSinistro;
    @Getter @Setter
    private TipoSinistro tipo;
    @Getter @Setter
    private int sequencial;
    @Getter @Setter
    private String numeroApolice;

    public Sinistro(String numero, Veiculo veiculo, LocalDateTime dataHoraSinistro, LocalDateTime dataHoraRegistro, String usuarioRegistro, BigDecimal valorSinistro, TipoSinistro tipo) {
        this.numero = numero;
        this.veiculo = veiculo;
        this.dataHoraSinistro = dataHoraSinistro;
        this.dataHoraRegistro = dataHoraRegistro;
        this.usuarioRegistro = usuarioRegistro;
        this.valorSinistro = valorSinistro;
        this.tipo = tipo;
    }

    public String getIdUnico() {
        return getNumero();
    }
}