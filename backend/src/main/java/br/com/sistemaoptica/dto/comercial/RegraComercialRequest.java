package br.com.sistemaoptica.dto.comercial;

import br.com.sistemaoptica.entity.TipoRegraComercial;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record RegraComercialRequest(@NotNull Long servicoId, @NotNull TipoRegraComercial tipo,
        @NotNull @DecimalMin("0.00") @DecimalMax("1000000.00") BigDecimal valor) {}
