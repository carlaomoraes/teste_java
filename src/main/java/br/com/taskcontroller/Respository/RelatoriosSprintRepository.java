package br.com.taskcontroller.Respository;

import br.com.taskcontroller.DTO.Relatorios.*;
import br.com.taskcontroller.Modelo.Sprint;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import br.com.taskcontroller.Record.Sprint.SprintListagemDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import br.com.taskcontroller.Record.Relatorios.RelatorioSprintDTO;

import java.math.BigDecimal;
import java.util.List;
import java.time.LocalDate;

public interface RelatoriosSprintRepository extends JpaRepository<Sprint, Long> {
    @Query("""
    SELECT new br.com.taskcontroller.Record.Relatorios.RelatorioSprintDTO(
                s.empreendimento.idempreendimento,
                s.empreendimento.descempreendimento,
                s.idsprint,
                s.descsprint,
                s.dtiniciosprint,
                s.dtfinalsprint,
                s.status.descstatus,
                s.status.cor,
                COUNT(DISTINCT(e.idestoria)),
                COUNT(DISTINCT(t.idtarefa)),
                SUM(COALESCE(t.horas_estimadas,0)),
                SUM(COALESCE(t.horas_realizadas,0)),
                "",
                "",
                0.00BD
    )
    FROM Sprint s
    JOIN SprintEstoria se on se.sprint.idsprint = s.idsprint
    JOIN se.estoria e
    LEFT JOIN Tarefa t on t.estoria.idestoria = e.idestoria
    WHERE s.empreendimento.idempreendimento = :idempreendimento
    GROUP BY
        s.empreendimento.idempreendimento,
        s.empreendimento.descempreendimento,
        s.idsprint,
        s.descsprint,
        s.dtiniciosprint,
        s.dtfinalsprint,
        s.status.descstatus,
        s.status.cor
    ORDER BY s.dtiniciosprint
""")
    List<RelatorioSprintDTO> relatorioSprintPorEmpreendimento(@Param("idempreendimento") Long idempreendimento);

    @Query("""
    SELECT new br.com.taskcontroller.Record.Relatorios.RelatorioSprintDTO(
                s.empreendimento.idempreendimento,
                s.empreendimento.descempreendimento,
                s.idsprint,
                s.descsprint,
                s.dtiniciosprint,
                s.dtfinalsprint,
                s.status.descstatus,
                s.status.cor,
                COUNT(DISTINCT(e.idestoria)),
                COUNT(DISTINCT(t.idtarefa)),
                SUM(COALESCE(t.horas_estimadas,0)),
                SUM(COALESCE(t.horas_realizadas,0)),
                "",
                "",
                0.00BD
    )
    FROM Sprint s
    JOIN SprintEstoria se on se.sprint.idsprint = s.idsprint
    JOIN se.estoria e
    LEFT JOIN Tarefa t on t.estoria.idestoria = e.idestoria
    WHERE s.idsprint in (:idSprint)
    GROUP BY
        s.empreendimento.idempreendimento,
        s.empreendimento.descempreendimento,
        s.idsprint,
        s.descsprint,
        s.dtiniciosprint,
        s.dtfinalsprint,
        s.status.descstatus,
        s.status.cor
    ORDER BY s.dtiniciosprint
""")
    List<RelatorioSprintDTO> relatorioSprintPorID(@Param("idSprint") List<Long> idSprint);

    @Query("""
    SELECT new br.com.taskcontroller.Record.Relatorios.RelatorioSprintDTO(
                s.empreendimento.idempreendimento,
                s.empreendimento.descempreendimento,
                s.idsprint,
                s.descsprint,
                s.dtiniciosprint,
                s.dtfinalsprint,
                s.status.descstatus,
                s.status.cor,
                COUNT(DISTINCT(e.idestoria)),
                COUNT(DISTINCT(t.idtarefa)),
                SUM(COALESCE(t.horas_estimadas,0)),
                SUM(COALESCE(t.horas_realizadas,0)),
                "",
                "",
                0.00BD
    )
    FROM Sprint s
    JOIN SprintEstoria se on se.sprint.idsprint = s.idsprint
    JOIN se.estoria e
    LEFT JOIN Tarefa t on t.estoria.idestoria = e.idestoria
    WHERE s.dtiniciosprint <= :data_final
      AND s.dtfinalsprint >= :data_inicial
    GROUP BY
        s.empreendimento.idempreendimento,
        s.empreendimento.descempreendimento,
        s.idsprint,
        s.descsprint,
        s.dtiniciosprint,
        s.dtfinalsprint,
        s.status.descstatus,
        s.status.cor
    ORDER BY s.dtiniciosprint
""")
    List<RelatorioSprintDTO> relatorioSprintPorPeriodo(@Param("data_inicial") LocalDate data_inicial,
                                                       @Param("data_final") LocalDate data_final);

    @Query("""
    select new br.com.taskcontroller.Record.Sprint.SprintListagemDTO(
            s.empreendimento.idempreendimento,
            s.idsprint,
            s.descsprint,
            s.dtiniciosprint,
            s.dtfinalsprint,
            s.visivel,
            s.status.idstatus,
            s.status.descstatus,
            s.status.cor,
            DATEDIFF(s.dtfinalsprint,s.dtiniciosprint))
    from Sprint s
    JOIN StatusEntidades se on s.status.idstatus = se.idstatus
     AND se.cancelado = true
     AND se.finalizado = true
ORDER BY s.idsprint
""")
    List<SprintListagemDTO> listarSprints();

    @Query("""
        SELECT new br.com.taskcontroller.DTO.Relatorios.RelatorioHorasTarefaDTO(
               s.idsprint,
               s.descsprint,
               ep.idepico,
               ep.nome,
               e.idestoria,
               e.descestoria,
               t.idtarefa,
               t.desctarefa,
               r.nome,
               st.descstatus,
               COALESCE(t.horas_estimadas, 0),
               COALESCE(t.horas_realizadas, 0),
               "",
               "",
               COALESCE(CAST(t.horas_estimadas AS Long), 0) - COALESCE(CAST(t.horas_realizadas AS Long), 0),
               "",
               0
          )
    FROM Sprint s
    JOIN SprintEstoria se ON se.sprint.idsprint = s.idsprint
    JOIN se.estoria e
    JOIN e.epico ep
    JOIN Tarefa t ON t.estoria.idestoria = e.idestoria
    LEFT JOIN t.responsavel r
    LEFT JOIN t.status st
    WHERE s.idsprint IN (:idSprint)
    ORDER BY
            s.dtiniciosprint,
            s.idsprint,
            ep.idepico,
            e.idestoria,
            t.idtarefa
""")
    List<RelatorioHorasTarefaDTO> gerarRelatorioHorasDetalhado(@Param("idSprint") List<Long> idSprint);

    @Query("""
    SELECT new br.com.taskcontroller.DTO.Relatorios.RelatorioEmpreendimentoDTO(
        emp.idempreendimento,
        emp.descempreendimento,
        COUNT(DISTINCT ep.idepico),
        COUNT(DISTINCT e.idestoria),
        COUNT(DISTINCT t.idtarefa),
        SUM(COALESCE(t.horas_estimadas, 0)),
        SUM(COALESCE(t.horas_realizadas, 0)),
        "",
        "",
        SUM(COALESCE(CAST(t.horas_estimadas AS Long), 0) - COALESCE(CAST(t.horas_realizadas AS Long), 0)),
        ""
    )
    FROM Empreendimento emp
    LEFT JOIN Epico ep ON ep.empreendimento.idempreendimento = emp.idempreendimento
    LEFT JOIN Estoria e ON e.epico.idepico = ep.idepico
    LEFT JOIN Tarefa t ON t.estoria.idestoria = e.idestoria
    WHERE (:idEmpreendimento IS NULL OR emp.idempreendimento = :idEmpreendimento)
    GROUP BY
        emp.idempreendimento,
        emp.descempreendimento
""")
    List<RelatorioEmpreendimentoDTO> gerarRelatorioPorEmpreendimento(@Param("idEmpreendimento") Long idEmpreendimento);
//----------
    @Query("""
    SELECT new br.com.taskcontroller.DTO.Relatorios.RelatorioEmpreendimentoDetalhadoDTO(
        emp.idempreendimento,
        emp.descempreendimento,
        ep.idepico,
        ep.nome,
        e.idestoria,
        e.descestoria,
        t.idtarefa,
        t.desctarefa,
        c.nome,
        r.nome,
        COALESCE(t.horas_estimadas, 0),
        COALESCE(t.horas_realizadas, 0),
        "",
        "",
        COALESCE(CAST(t.horas_estimadas AS Long), 0) - COALESCE(CAST(t.horas_realizadas AS Long), 0),
        ""
    )
    FROM Empreendimento emp
    JOIN Epico ep ON ep.empreendimento.idempreendimento = emp.idempreendimento
    JOIN Estoria e ON e.epico.idepico = ep.idepico
    JOIN Tarefa t ON t.estoria.idestoria = e.idestoria
    LEFT JOIN t.responsavel r
    LEFT JOIN t.criador c
    WHERE (:idEmpreendimento IS NULL OR emp.idempreendimento = :idEmpreendimento)
    ORDER BY
        emp.idempreendimento,
        emp.descempreendimento,
        ep.idepico,
        ep.nome,
        e.idestoria,
        e.descestoria,
        t.idtarefa,
        t.desctarefa,
        c.nome,
        r.nome
""")
    List<RelatorioEmpreendimentoDetalhadoDTO> gerarRelatorioPorEmpreendimentoDetalhado(@Param("idEmpreendimento") Long idEmpreendimento);

    @Query("""
    SELECT new br.com.taskcontroller.DTO.Relatorios.RelatorioCustoSprintDTO(
        emp.idempreendimento,
        emp.descempreendimento,
        sp.idsprint,
        sp.descsprint,
        t.idtarefa,

        CAST(t.horas_estimadas AS Long),
        CAST(t.horas_realizadas AS Long),

        '',
        '',

        CAST(
            ROUND(
                (t.horas_estimadas * COALESCE(t.valorhora_estimado, 0))
                / 3600.0, 2
            ) AS BigDecimal
        ),

        CAST(
            COALESCE(
                ROUND(
                    SUM(
                        CAST(FUNCTION('TIME_TO_SEC', tg.hora_execucao) AS Long)
                        * tg.valorhora
                    ) / 3600.0, 2
                ), 0
            ) AS BigDecimal
        ),
        COALESCE(t.valorhora_estimado, 0),
        COALESCE(SUM(tg.valorhora), 0)
    )
    FROM Sprint sp
    JOIN SprintEstoria se ON se.sprint.idsprint = sp.idsprint
    JOIN Estoria e ON e.idestoria = se.estoria.idestoria
    JOIN Tarefa t ON t.estoria.idestoria = e.idestoria
    JOIN Empreendimento emp ON emp.idempreendimento = sp.empreendimento.idempreendimento
    LEFT JOIN TempoGasto tg ON tg.tarefa.idtarefa = t.idtarefa

    WHERE (:idEmpreendimento IS NULL
        OR emp.idempreendimento = :idEmpreendimento)

    GROUP BY
        emp.idempreendimento,
        emp.descempreendimento,
        sp.idsprint,
        sp.descsprint,
        t.idtarefa,
        t.horas_estimadas,
        t.horas_realizadas,
        t.valorhora_estimado

    ORDER BY emp.idempreendimento, sp.idsprint, t.idtarefa
    """)
    List<RelatorioCustoSprintDTO> calcularCustoRealizado(
            @Param("idEmpreendimento") Long idEmpreendimento
    );
    @Query("""
    SELECT new br.com.taskcontroller.DTO.Relatorios.RelatorioEmpreendimentoCustoDetalhadoDTO(
        emp.idempreendimento,
        emp.descempreendimento,
        ep.idepico,
        ep.nome,
        e.idestoria,
        e.descestoria,
        t.idtarefa,
        t.desctarefa,
        c.nome,
        r.nome,

        CAST(COALESCE(t.horas_estimadas, 0) AS Long),
        CAST(COALESCE(t.horas_realizadas, 0) AS Long),

        '',
        '',

        CAST(
            COALESCE(t.horas_estimadas, 0) -
            COALESCE(t.horas_realizadas, 0)
            AS Long
        ),

        '',

        CAST(
            ROUND(
                (COALESCE(t.horas_estimadas, 0) *
                 COALESCE(t.valorhora_estimado, 0)) / 3600.0,
                2
            ) AS BigDecimal
        ),

        CAST(
            COALESCE(
                ROUND(
                    SUM(
                        CAST(FUNCTION('TIME_TO_SEC',
                            tg.hora_execucao) AS Long)
                        * tg.valorhora
                    ) / 3600.0,
                    2
                ), 0
            ) AS BigDecimal
        ),

        COALESCE(t.valorhora_estimado, 0),

        CAST(
            COALESCE(
                ROUND(
                    SUM(
                        CAST(FUNCTION('TIME_TO_SEC',
                            tg.hora_execucao) AS Long)
                        * tg.valorhora
                    )
                    /
                    NULLIF(
                        SUM(
                            CAST(FUNCTION('TIME_TO_SEC',
                                tg.hora_execucao) AS Long)
                        ), 0
                    ),
                    2
                ), 0
            ) AS BigDecimal
        )
    )

    FROM Tarefa t
    JOIN t.estoria e
    JOIN e.epico ep
    JOIN ep.empreendimento emp

    LEFT JOIN t.criador c
    LEFT JOIN t.responsavel r
    LEFT JOIN TempoGasto tg
        ON tg.tarefa.idtarefa = t.idtarefa

    WHERE (:idEmpreendimento IS NULL
        OR emp.idempreendimento = :idEmpreendimento)

    GROUP BY
        emp.idempreendimento,
        emp.descempreendimento,
        ep.idepico,
        ep.nome,
        e.idestoria,
        e.descestoria,
        t.idtarefa,
        t.desctarefa,
        c.nome,
        r.nome,
        t.horas_estimadas,
        t.horas_realizadas,
        t.valorhora_estimado

    ORDER BY
        emp.idempreendimento,
        ep.idepico,
        e.idestoria,
        t.idtarefa
""")
    List<RelatorioEmpreendimentoCustoDetalhadoDTO>  gerarRelatorioCustoDetalhado(@Param("idEmpreendimento") Long idEmpreendimento
    );
}
