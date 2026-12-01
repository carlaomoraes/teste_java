package br.com.taskcontroller.DTO.Relatorios;

import java.math.BigDecimal;

public record RelatorioEmpreendimentoDetalhadoDTO(
        Long idempreendimento,
        String descempreendimento,
        Long idepico,
        String nomeepico,
        Long idestoria,
        String descestoria,
        Long idtarefa,
        String desctarefa,
        String criador,
        String responsavel,
        int totalHorasEstimadas,
        int totalHorasRealizadas,
        String totalHorasEstimadas60,
        String totalHorasRealizadas60,
        Long Saldo,
        String Saldo60)
{
}
