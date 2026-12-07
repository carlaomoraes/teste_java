package br.com.taskcontroller.DTO.Tarefa;

import br.com.taskcontroller.Modelo.Estoria;
import br.com.taskcontroller.Modelo.StatusEntidades;
import br.com.taskcontroller.Modelo.TipoTarefa;
import br.com.taskcontroller.Modelo.Usuario;
import jakarta.persistence.Column;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TarefaResponseDTO {
    private Long idtarefa;
    private String desctarefa;
    private StatusEntidades status;
    private Estoria estoria;
    private Usuario criador;
    private Usuario responsavel;
    private int horas_estimadas;
    private int horas_realizadas;
    private boolean bloqueada;
    private LocalDate data_inicio;
    private LocalDate data_fim_prevista;
    private LocalDate data_conclusao;
    private TipoTarefa tipoTarefa;
    @Column(precision = 12, scale = 2)
    private BigDecimal valorhora_estimado;

    public Long getIdtarefa() {
        return idtarefa;
    }

    public void setIdtarefa(Long idtarefa) {
        this.idtarefa = idtarefa;
    }

    public String getDesctarefa() {
        return desctarefa;
    }

    public void setDesctarefa(String desctarefa) {
        this.desctarefa = desctarefa;
    }

    public StatusEntidades getStatus() {
        return status;
    }

    public void setStatus(StatusEntidades status) {
        this.status = status;
    }

    public Estoria getEstoria() {
        return estoria;
    }

    public void setEstoria(Estoria estoria) {
        this.estoria = estoria;
    }

    public Usuario getCriador() {
        return criador;
    }

    public void setCriador(Usuario criador) {
        this.criador = criador;
    }

    public Usuario getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(Usuario responsavel) {
        this.responsavel = responsavel;
    }

    public int getHoras_estimadas() {
        return horas_estimadas;
    }

    public void setHoras_estimadas(int horas_estimadas) {
        this.horas_estimadas = horas_estimadas;
    }

    public int getHoras_realizadas() {
        return horas_realizadas;
    }

    public void setHoras_realizadas(int horas_realizadas) {
        this.horas_realizadas = horas_realizadas;
    }

    public boolean isBloqueada() {
        return bloqueada;
    }

    public void setBloqueada(boolean bloqueada) {
        this.bloqueada = bloqueada;
    }

    public LocalDate getData_inicio() {
        return data_inicio;
    }

    public void setData_inicio(LocalDate data_inicio) {
        this.data_inicio = data_inicio;
    }

    public LocalDate getData_fim_prevista() {
        return data_fim_prevista;
    }

    public void setData_fim_prevista(LocalDate data_fim_prevista) {
        this.data_fim_prevista = data_fim_prevista;
    }

    public LocalDate getData_conclusao() {
        return data_conclusao;
    }

    public void setData_conclusao(LocalDate data_conclusao) {
        this.data_conclusao = data_conclusao;
    }

    public TipoTarefa getTipoTarefa() {
        return tipoTarefa;
    }

    public void setTipoTarefa(TipoTarefa tipoTarefa) {
        this.tipoTarefa = tipoTarefa;
    }

    public BigDecimal getValorhora_estimado() {
        return valorhora_estimado;
    }

    public void setValorhora_estimado(BigDecimal valorhora_estimado) {
        this.valorhora_estimado = valorhora_estimado;
    }
}
