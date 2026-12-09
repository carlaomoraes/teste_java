package br.com.taskcontroller.DTO.Relatorios;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class RelatorioCustoSprintDTO {
    private Long idEmpreendimento;
    private String descempreendimento;
    private Long idSprint;
    private String descSprint;
    private Long idtarefa;
    private Long totalHorasEstimadas;
    private Long totalHorasRealizadas;
    private String totalHorasEstimadas60;
    private String totalHorasRealizadas60;

    private BigDecimal custoEstimado;
    private BigDecimal custoRealizado;

    private BigDecimal valorHoraEstimado;
    private BigDecimal valorHoraMedioRealizado;


    public RelatorioCustoSprintDTO(Long idEmpreendimento, String descempreendimento,
                                   Long idSprint, String descSprint,  Long idtarefa,
                                   Long totalHorasEstimadas, Long totalHorasRealizadas,
                                   String totalHorasEstimadas60,String totalHorasRealizadas60,
                                   BigDecimal custoEstimado,BigDecimal custoRealizado,
                                   BigDecimal valorHoraEstimado,BigDecimal valorHoraMedioRealizado) {
        this.idEmpreendimento = idEmpreendimento;
        this.descempreendimento = descempreendimento;
        this.idSprint = idSprint;
        this.descSprint = descSprint;
        this.idtarefa = idtarefa;
        this.totalHorasEstimadas = totalHorasEstimadas;
        this.totalHorasRealizadas = totalHorasRealizadas;
        this.totalHorasEstimadas60 = totalHorasEstimadas60;
        this.totalHorasRealizadas60 = totalHorasRealizadas60;
        this.custoEstimado = custoEstimado;
        this.custoRealizado = custoRealizado;
        this.valorHoraEstimado = valorHoraEstimado;
        this.valorHoraMedioRealizado = valorHoraMedioRealizado;
    }

    public RelatorioCustoSprintDTO() {

    }
}
