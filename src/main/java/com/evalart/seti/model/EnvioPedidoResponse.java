package com.evalart.seti.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EnvioPedidoResponse {
    private String codigoEnvio;
    private String estado;
}
