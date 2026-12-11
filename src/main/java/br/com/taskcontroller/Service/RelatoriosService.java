package br.com.taskcontroller.Service;

import br.com.taskcontroller.DTO.Relatorios.*;
import br.com.taskcontroller.Record.Sprint.SprintListagemDTO;
import br.com.taskcontroller.Utilidades.ResolveTempo;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import br.com.taskcontroller.Record.Relatorios.RelatorioSprintDTO;
import br.com.taskcontroller.Respository.RelatoriosSprintRepository;

import java.util.List;
import java.time.LocalDate;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.stream.Collectors;


@Service
public class RelatoriosService {

    @Autowired
    private RelatoriosSprintRepository repository;

    public List<RelatorioSprintDTO> relatorioSprintPorEmpreendimento(
            Long idempreendimento) {

        ResolveTempo resolveTempo = new ResolveTempo();

        List<RelatorioSprintDTO> relatorios =
                repository.relatorioSprintPorEmpreendimento(idempreendimento);

        return relatorios.stream()
                .map(r -> {

                    BigDecimal estimadas = BigDecimal.valueOf(r.totalHorasEstimadas());
                    BigDecimal realizadas = BigDecimal.valueOf(r.totalHorasRealizadas());

                    BigDecimal progresso = BigDecimal.ZERO;

                    if (estimadas.compareTo(BigDecimal.ZERO) > 0) {
                        progresso = realizadas
                                .multiply(BigDecimal.valueOf(100))
                                .divide(estimadas, 2, RoundingMode.HALF_UP);
                    }

                    return new RelatorioSprintDTO(
                            r.idempreendimento(),
                            r.descempreendimento(),
                            r.idsprint(),
                            r.descsprint(),
                            r.dtiniciosprint(),
                            r.dtfinalsprint(),
                            r.descstatus(),
                            r.corstatus(),
                            r.contEstorias(),
                            r.contTarefas(),
                            r.totalHorasEstimadas(),
                            r.totalHorasRealizadas(),
                            resolveTempo.transformarToSexagesimal(estimadas.longValue()),
                            resolveTempo.transformarToSexagesimal(realizadas.longValue()),
                            progresso
                    );
                })
                .toList();
    }
    public List<RelatorioSprintDTO> relatorioSprintPorID(
            List<Long> idSprint) {

        ResolveTempo resolveTempo = new ResolveTempo();

        List<RelatorioSprintDTO> relatorios =
                repository.relatorioSprintPorID(idSprint);

        return relatorios.stream()
                .map(r -> {
                    BigDecimal estimadas = BigDecimal.valueOf(r.totalHorasEstimadas());
                    BigDecimal realizadas = BigDecimal.valueOf(r.totalHorasRealizadas());

                    BigDecimal progresso = BigDecimal.ZERO;

                    if (estimadas.compareTo(BigDecimal.ZERO) > 0) {

                        progresso = realizadas
                                .multiply(BigDecimal.valueOf(100))
                                .divide(estimadas, 2, RoundingMode.HALF_UP);
                    }

                    return new RelatorioSprintDTO(
                            r.idempreendimento(),
                            r.descempreendimento(),
                            r.idsprint(),
                            r.descsprint(),
                            r.dtiniciosprint(),
                            r.dtfinalsprint(),
                            r.descstatus(),
                            r.corstatus(),
                            r.contEstorias(),
                            r.contTarefas(),
                            r.totalHorasEstimadas(),
                            r.totalHorasRealizadas(),
                            resolveTempo.transformarToSexagesimal(estimadas.longValue()),
                            resolveTempo.transformarToSexagesimal(realizadas.longValue()),
                            progresso
                    );
                })
                .toList();
    }
    public List<RelatorioSprintDTO> relatorioSprintPorPeriodo(
            LocalDate data_inicial,
            LocalDate data_final) {

        ResolveTempo resolveTempo = new ResolveTempo();

        List<RelatorioSprintDTO> relatorios = repository.relatorioSprintPorPeriodo(data_inicial, data_final);

        return relatorios.stream()
                .map(r -> {
                    BigDecimal estimadas = BigDecimal.valueOf(r.totalHorasEstimadas());
                    BigDecimal realizadas = BigDecimal.valueOf(r.totalHorasRealizadas());

                    BigDecimal progresso = BigDecimal.ZERO;

                    if (estimadas.compareTo(BigDecimal.ZERO) > 0) {

                        progresso = realizadas
                                .multiply(BigDecimal.valueOf(100))
                                .divide(estimadas, 2, RoundingMode.HALF_UP);
                    }

                    return new RelatorioSprintDTO(
                            r.idempreendimento(),
                            r.descempreendimento(),
                            r.idsprint(),
                            r.descsprint(),
                            r.dtiniciosprint(),
                            r.dtfinalsprint(),
                            r.descstatus(),
                            r.corstatus(),
                            r.contEstorias(),
                            r.contTarefas(),
                            r.totalHorasEstimadas(),
                            r.totalHorasRealizadas(),
                            resolveTempo.transformarToSexagesimal(estimadas.longValue()),
                            resolveTempo.transformarToSexagesimal(realizadas.longValue()),
                            progresso
                    );
                })
                .toList();
    }

    public List<SprintListagemDTO> listarSprints() {
        return repository.listarSprints();
    }

    public List<RelatorioHorasTarefaDTO> gerarRelatorioHorasDetalhado(@Param("idSprint") List<Long> idSprint) {
        ResolveTempo resolveTempo = new ResolveTempo();

        List<RelatorioHorasTarefaDTO> relatorios = repository.gerarRelatorioHorasDetalhado(idSprint);

        List<RelatorioHorasTarefaDTO> tarefas = relatorios.stream()
                .map(r -> {
                    return new RelatorioHorasTarefaDTO(
                            r.idsprint(),
                            r.descsprint(),
                            r.idepico(),
                            r.descepico(),
                            r.idestoria(),
                            r.descestoria(),
                            r.idtarefa(),
                            r.desctarefa(),
                            r.responsavel(),
                            r.descstatus(),
                            r.totalHorasEstimadas(),
                            r.totalHorasRealizadas(),
                            resolveTempo.transformarToSexagesimal(r.totalHorasEstimadas()),
                            resolveTempo.transformarToSexagesimal(r.totalHorasRealizadas()),
                            r.Saldo(),
                            resolveTempo.transformarToSexagesimal(r.totalHorasEstimadas() - r.totalHorasRealizadas()),
                            r.totalizacaoTarefa()
                            );
                })
                .toList();
        // TOTALIZAÇÃO PARA TESTE
        RelatorioTotalHorasDTO total = totalizarHoras(tarefas);

        List<RelatorioHorasEstoriasDTO> estorias = agruparPorEstoria(tarefas);
        List<RelatorioHorasEpicoDTO> epicos = agruparPorEpico(tarefas);
        List<RelatorioHorasSprintDTO> sprints = agruparPorSprint(tarefas);
        return tarefas;
    }
    private RelatorioTotalHorasDTO totalizarHoras(List<RelatorioHorasTarefaDTO> tarefas) {
        ResolveTempo resolveTempo = new ResolveTempo();

        BigDecimal estimadas = tarefas.stream()
                .map(RelatorioHorasTarefaDTO::totalHorasEstimadas)
                .map(BigDecimal::valueOf)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal realizadas = tarefas.stream()
                .map(RelatorioHorasTarefaDTO::totalHorasRealizadas)
                .map(BigDecimal::valueOf)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal saldo = estimadas.subtract(realizadas);

        RelatorioTotalHorasDTO total = new RelatorioTotalHorasDTO();

        total.setTotalHorasEstimadas(estimadas);
        total.setTotalHorasRealizadas(realizadas);
        total.setSaldo(saldo);

        total.setTotalHorasEstimadas60(resolveTempo.transformarToSexagesimal(estimadas.longValue()));

        total.setTotalHorasRealizadas60(resolveTempo.transformarToSexagesimal(realizadas.longValue()));

        total.setSaldo60(resolveTempo.transformarToSexagesimal(saldo.longValue()));

        total.setTotalTarefas((long) tarefas.size());

        total.setTotalEpicos(tarefas.stream()
                .map(RelatorioHorasTarefaDTO::idepico)
                .distinct()
                .count()
        );

        total.setTotalEstorias(
                tarefas.stream()
                        .map(RelatorioHorasTarefaDTO::idestoria)
                        .distinct()
                        .count()
        );

        total.setTotalTarefas(
                tarefas.stream()
                        .map(RelatorioHorasTarefaDTO::idtarefa)
                        .distinct()
                        .count()
        );
        return total;
    }

    private List<RelatorioHorasEstoriasDTO> agruparPorEstoria(
            List<RelatorioHorasTarefaDTO> tarefas) {

        return tarefas.stream()
                .collect(Collectors.groupingBy(
                        RelatorioHorasTarefaDTO::idestoria,
                        LinkedHashMap::new,
                        Collectors.toList()
                ))
                .values()
                .stream()
                .map(lista -> new RelatorioHorasEstoriasDTO(
                        lista.get(0).idtarefa(),
                        lista.get(0).idestoria(),
                        lista.get(0).descestoria(),
                        lista.get(0).idepico(),
                        lista.get(0).descepico(),
                        lista.get(0).totalHorasEstimadas(),
                        lista.get(0).totalHorasRealizadas(),
                        BigDecimal.ZERO,
                        BigDecimal.ZERO,
                        lista))
                .toList();
    }
    private List<RelatorioHorasEpicoDTO> agruparPorEpico(
            List<RelatorioHorasTarefaDTO> tarefas) {

        return tarefas.stream()
                .collect(Collectors.groupingBy(
                        RelatorioHorasTarefaDTO::idepico,
                        LinkedHashMap::new,
                        Collectors.toList()
                ))
                .values()
                .stream()
                .map(lista -> new RelatorioHorasEpicoDTO(
                        lista.get(0).idepico(),
                        lista.get(0).descepico(),
                        totalizarHoras(lista),
                        agruparPorEstoria(lista)
                ))
                .toList();
    }

    private List<RelatorioHorasSprintDTO> agruparPorSprint(
            List<RelatorioHorasTarefaDTO> tarefas) {

        return tarefas.stream()
                .collect(Collectors.groupingBy(
                        RelatorioHorasTarefaDTO::idsprint,
                        LinkedHashMap::new,
                        Collectors.toList()
                ))
                .values()
                .stream()
                .map(lista -> new RelatorioHorasSprintDTO(
                        lista.get(0).idsprint(),
                        lista.get(0).descsprint(),
                        totalizarHoras(lista),
                        agruparPorEpico(lista)
                ))
                .toList();
    }

    public RelatorioTotalHorasDTO gerarRelatorioHorasConsolidado(
            List<Long> idSprint) {
        return new RelatorioTotalHorasDTO(totalizarHoras(gerarRelatorioHorasDetalhado(idSprint)));
    }

    public List<RelatorioEmpreendimentoDTO> gerarRelatorioPorEmpreendimento(Long idEmpreendimento){
        ResolveTempo resolveTempo = new ResolveTempo();

        List<RelatorioEmpreendimentoDTO> relatorios = repository.gerarRelatorioPorEmpreendimento(idEmpreendimento);


        return relatorios.stream()
                .map(r -> {
                    return new RelatorioEmpreendimentoDTO(
                            r.idempreendimento(),
                            r.descempreendimento(),
                            r.contepico(),
                            r.contestoria(),
                            r.conttarefa(),
                            r.totalHorasEstimadas(),
                            r.totalHorasRealizadas(),
                            resolveTempo.transformarToSexagesimal(r.totalHorasEstimadas()),
                            resolveTempo.transformarToSexagesimal(r.totalHorasRealizadas()),
                            r.Saldo(),
                            resolveTempo.transformarToSexagesimal(r.totalHorasEstimadas() - r.totalHorasRealizadas())
                    );
                })
                .toList();
    }

    public List<RelatorioEmpreendimentoDetalhadoDTO> gerarRelatorioPorEmpreendimentoDetalhado(Long idEmpreendimento){
        ResolveTempo resolveTempo = new ResolveTempo();

        List<RelatorioEmpreendimentoDetalhadoDTO> relatorios = repository.gerarRelatorioPorEmpreendimentoDetalhado(idEmpreendimento);

        return relatorios.stream()
                .map(r -> {
                    return new RelatorioEmpreendimentoDetalhadoDTO(
                            r.idempreendimento(),
                            r.descempreendimento(),
                            r.idepico(),
                            r.nomeepico(),
                            r.idestoria(),
                            r.descestoria(),
                            r.idtarefa(),
                            r.desctarefa(),
                            r.criador(),
                            r.responsavel(),
                            r.totalHorasEstimadas(),
                            r.totalHorasRealizadas(),
                            resolveTempo.transformarToSexagesimal(r.totalHorasEstimadas()),
                            resolveTempo.transformarToSexagesimal(r.totalHorasRealizadas()),
                            r.Saldo(),
                            resolveTempo.transformarToSexagesimal(r.totalHorasEstimadas() - r.totalHorasRealizadas())
                    );
                })
                .toList();
    }
    public List<RelatorioCustoSprintDTO> gerarRelatorioCustoPorEmpreendimento(Long idEmpreendimento){
        ResolveTempo resolveTempo = new ResolveTempo();
        List<RelatorioCustoSprintDTO> relatorios = repository.calcularCustoRealizado(idEmpreendimento);
        return relatorios.stream()
                .map(r -> {
                    return new RelatorioCustoSprintDTO(
                           r.getIdEmpreendimento(),
                           r.getDescempreendimento(),
                           r.getIdsprint(),
                           r.getDescsprint(),
                           r.getIdtarefa(),
                           r.getTotalHorasEstimadas(),
                           r.getTotalHorasRealizadas(),
                           resolveTempo.transformarToSexagesimal(r.getTotalHorasEstimadas()),
                           resolveTempo.transformarToSexagesimal(r.getTotalHorasRealizadas()),
                           r.getCustoEstimado(),
                           r.getCustoRealizado(),
                           r.getValorHoraEstimado(),
                           r.getValorHoraMedioRealizado()
                            );
                })
                .toList();
    }
    public List<RelatorioEmpreendimentoCustoDetalhadoDTO> gerarRelatorioCustoPorEmpreendimentoDetalhado(Long idEmpreendimento){
        ResolveTempo resolveTempo = new ResolveTempo();
        List<RelatorioEmpreendimentoCustoDetalhadoDTO> relatorios = repository.gerarRelatorioCustoDetalhado(idEmpreendimento);
        return relatorios.stream()
                .map(r -> {
                    return new RelatorioEmpreendimentoCustoDetalhadoDTO(
                            r.getIdempreendimento(),
                            r.getDescempreendimento(),
                            r.getIdepico(),
                            r.getNomeepico(),
                            r.getIdestoria(),
                            r.getDescestoria(),
                            r.getIdtarefa(),
                            r.getDesctarefa(),
                            r.getCriador(),
                            r.getResponsavel(),
                            r.getTotalHorasEstimadas(),
                            r.getTotalHorasRealizadas(),
                            resolveTempo.transformarToSexagesimal(r.getTotalHorasEstimadas()),
                            resolveTempo.transformarToSexagesimal(r.getTotalHorasRealizadas()),
                            r.getSaldo(),
                            resolveTempo.transformarToSexagesimal(r.getTotalHorasEstimadas() - r.getTotalHorasRealizadas()),
                            r.getCustoEstimado(),
                            r.getCustoRealizado(),
                            r.getValorHoraEstimado(),
                            r.getValorHoraMedioRealizado()
                    );
                })
                .toList();
    }

}