package br.com.taskcontroller.DTO.Relatorios;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class RelatorioEmpreendimentoCustoDetalhadoDTO {
    private Long idempreendimento;
    private String descempreendimento;
    private Long idepico;
    private String nomeepico;
    private Long idestoria;
    private String descestoria;
    private Long idtarefa;
    private String desctarefa;
    private String criador;
    private String responsavel;
    private Long totalHorasEstimadas;
    private Long totalHorasRealizadas;
    private String totalHorasEstimadas60;
    private String totalHorasRealizadas60;
    private Long Saldo;
    private String Saldo60;
    private BigDecimal custoEstimado;
    private BigDecimal custoRealizado;
    private BigDecimal valorHoraEstimado;
    private BigDecimal valorHoraMedioRealizado;

    public RelatorioEmpreendimentoCustoDetalhadoDTO(Long idempreendimento, String descempreendimento, Long idepico,
                                                    String nomeepico, Long idestoria, String descestoria, Long idtarefa,
                                                    String desctarefa, String criador, String responsavel,
                                                    Long totalHorasEstimadas, Long totalHorasRealizadas,
                                                    String totalHorasEstimadas60, String totalHorasRealizadas60,
                                                    Long saldo, String saldo60, BigDecimal custoEstimado,
                                                    BigDecimal custoRealizado, BigDecimal valorHoraEstimado,
                                                    BigDecimal valorHoraMedioRealizado) {
        this.idempreendimento = idempreendimento;
        this.descempreendimento = descempreendimento;
        this.idepico = idepico;
        this.nomeepico = nomeepico;
        this.idestoria = idestoria;
        this.descestoria = descestoria;
        this.idtarefa = idtarefa;
        this.desctarefa = desctarefa;
        this.criador = criador;
        this.responsavel = responsavel;
        this.totalHorasEstimadas = totalHorasEstimadas;
        this.totalHorasRealizadas = totalHorasRealizadas;
        this.totalHorasEstimadas60 = totalHorasEstimadas60;
        this.totalHorasRealizadas60 = totalHorasRealizadas60;
        this.Saldo = saldo;
        this.Saldo60 = saldo60;
        this.custoEstimado = custoEstimado;
        this.custoRealizado = custoRealizado;
        this.valorHoraEstimado = valorHoraEstimado;
        this.valorHoraMedioRealizado = valorHoraMedioRealizado;
    }
}
