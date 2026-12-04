package br.ifg.urt.barbearia_api.mapper;

import br.ifg.urt.barbearia_api.dto.request.AgendamentoRequestDTO;
import br.ifg.urt.barbearia_api.dto.response.AgendamentoResponseDTO;
import br.ifg.urt.barbearia_api.model.Agendamento;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AgendamentoMapper {

    @Mapping(target = "idAgendamento", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "barbeiro", ignore = true)
    @Mapping(target = "servicos", ignore = true)
    @Mapping(target = "pagamento", ignore = true)
    Agendamento requestToEntity(AgendamentoRequestDTO dto);

    @Mapping(source = "cliente.nome", target = "nomeCliente")
    @Mapping(source = "barbeiro.nome", target = "nomeBarbeiro")
    @Mapping(target = "nomesServicos", expression = "java(entity.getServicos().stream().map(s -> s.getNome()).toList())")
    @Mapping(target = "valorTotal", expression = "java(entity.getServicos().stream().map(s -> s.getValor()).reduce(java.math.BigDecimal.ZERO, java.math.BigDecimal::add))")
    @Mapping(target = "statusPagamento", expression = "java(entity.getPagamento() != null ? entity.getPagamento().getStatus() : br.ifg.urt.barbearia_api.model.StatusPagamento.PENDENTE)")
    AgendamentoResponseDTO entityToResponse(Agendamento entity);
}