package com.evalart.seti.model;

import lombok.Data;

@Data
public class EnvioPedidoRequest {
    private String numPedido;
    private Integer cantidadPedido;
    private String codigoEAN;
    private String nombreProducto;
    private String numDocumento;
    private String direccion;
}
