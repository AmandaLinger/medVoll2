package med.voll.api.domain.consulta.validacoes;

import med.voll.api.domain.ValidacaoException;
import med.voll.api.domain.consulta.DadosCadastroConsulta;

public interface ValidadorAgendamentoDeConsultas {
    void validar(DadosCadastroConsulta dados);
}
