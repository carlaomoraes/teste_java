package br.com.taskcontroller.DTO.Relatorios;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class RelatorioCustoSprintDTO {
    Long id;
    String descricao;
    private Long totalHorasEstimadas;
    private Long totalHorasRealizadas;
    private Long saldo;

    private BigDecimal custoHorasEstimadas;
    private BigDecimal custoHorasRealizadas;
    private BigDecimal custo;

    public RelatorioCustoSprintDTO(Long id, String descricao, Long totalHorasEstimadas,
                                   Long totalHorasRealizadas, Long saldo, BigDecimal custoHorasEstimadas,
                                   BigDecimal custoHorasRealizadas, BigDecimal custo) {
        this.id = id;
        this.descricao = descricao;
        this.totalHorasEstimadas = totalHorasEstimadas;
        this.totalHorasRealizadas = totalHorasRealizadas;
        this.saldo = saldo;
        this.custoHorasEstimadas = custoHorasEstimadas;
        this.custoHorasRealizadas = custoHorasRealizadas;
        this.custo = custo;
    }

    public RelatorioCustoSprintDTO() {

    }
}
