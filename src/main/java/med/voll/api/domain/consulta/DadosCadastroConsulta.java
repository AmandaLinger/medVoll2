package med.voll.api.domain.consulta;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import med.voll.api.domain.medico.Especialidade;

import java.time.LocalDateTime;

public record DadosCadastroConsulta(
        Long idMedico,

        @NotNull
        Long idPaciente,

        @NotNull
        @Future //informa que a data tem que ser no futuro
        LocalDateTime data,

        Especialidade especialidade) {
}
