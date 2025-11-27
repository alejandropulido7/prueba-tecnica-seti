package com.evalart.seti.controller;

import com.evalart.seti.model.EnviarPedidoRespuesta;
import com.evalart.seti.model.EnvioPedido;
import com.evalart.seti.model.EnvioPedidoResponse;
import com.evalart.seti.service.BusinessLogic;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@Log4j2
public class MessagingController {

    private final BusinessLogic businessLogic;

    @PostMapping(path = "/", consumes = "application/json", produces = "application/json")
    public ResponseEntity<?> takeMessage(@RequestBody EnvioPedido envioPedido){
        var responseXMLFormat = businessLogic.responseAPI(envioPedido);

        return ResponseEntity.ok(EnviarPedidoRespuesta.builder()
                        .enviarPedidoRespuesta(EnvioPedidoResponse.builder()
                                .codigoEnvio(responseXMLFormat.getCodigo())
                                .estado(responseXMLFormat.getMensaje())
                                .build())
                .build());
    }
}
