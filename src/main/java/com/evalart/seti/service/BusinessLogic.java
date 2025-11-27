package com.evalart.seti.service;

import com.evalart.seti.model.EnvioPedido;
import com.evalart.seti.model.EnvioPedidoResponseXML;

public interface BusinessLogic {
    EnvioPedidoResponseXML responseAPI(EnvioPedido envioPedido);
}
