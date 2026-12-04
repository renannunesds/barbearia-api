package br.ifg.urt.barbearia_api.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "agendamentos")
public class Agendamento implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAgendamento;

    @Column(nullable = false)
    private LocalDate data;

    @Column(nullable = false)
    private LocalTime horario;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private StatusAgendamento status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "barbeiro_id", nullable = false)
    private Barbeiro barbeiro;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "agendamento_servicos",
            joinColumns = @JoinColumn(name = "agendamento_id"),
            inverseJoinColumns = @JoinColumn(name = "servico_id")
    )
    private List<Servico> servicos = new ArrayList<>();

    @OneToOne(mappedBy = "agendamento", cascade = CascadeType.ALL)
    private Pagamento pagamento;

    public Agendamento() {
    }

    public Agendamento(Long idAgendamento, LocalDate data, LocalTime horario, StatusAgendamento status,
                       Cliente cliente, Barbeiro barbeiro, List<Servico> servicos, Pagamento pagamento) {
        this.idAgendamento = idAgendamento;
        this.data = data;
        this.horario = horario;
        this.status = status;
        this.cliente = cliente;
        this.barbeiro = barbeiro;
        this.servicos = servicos != null ? servicos : new ArrayList<>();
        this.pagamento = pagamento;
    }

    public Long getIdAgendamento() { return idAgendamento; }
    public void setIdAgendamento(Long idAgendamento) { this.idAgendamento = idAgendamento; }

    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }

    public LocalTime getHorario() { return horario; }
    public void setHorario(LocalTime horario) { this.horario = horario; }

    public StatusAgendamento getStatus() { return status; }
    public void setStatus(StatusAgendamento status) { this.status = status; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public Barbeiro getBarbeiro() { return barbeiro; }
    public void setBarbeiro(Barbeiro barbeiro) { this.barbeiro = barbeiro; }

    public List<Servico> getServicos() { return servicos; }
    public void setServicos(List<Servico> servicos) {
        this.servicos = servicos != null ? servicos : new ArrayList<>();
    }

    public Pagamento getPagamento() { return pagamento; }
    public void setPagamento(Pagamento pagamento) {
        this.pagamento = pagamento;
        if (pagamento != null && pagamento.getAgendamento() != this) {
            pagamento.setAgendamento(this);
        }
    }

    public void cancelarAgendamento() {
        this.status = StatusAgendamento.CANCELADO;
    }

    public void confirmarAgendamento() {
        this.status = StatusAgendamento.CONCLUIDO;
    }
}