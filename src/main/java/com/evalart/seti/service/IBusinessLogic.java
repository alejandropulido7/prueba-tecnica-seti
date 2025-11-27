package com.evalart.seti.service;

import com.evalart.seti.model.EnvioPedido;
import com.evalart.seti.model.EnvioPedidoResponseXML;
import com.evalart.seti.repository.IConsumeAPI;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Log4j2
public class IBusinessLogic implements BusinessLogic {

    private final ConvertService convertService;
    private final IConsumeAPI consumeAPI;

    @Override
    public EnvioPedidoResponseXML responseAPI(EnvioPedido envioPedidoRequest) {
        String jsonObject = convertService.objectToJson(envioPedidoRequest);
        String xmlObject = convertService.jsonToXml(jsonObject);
        log.info("Convertido: ");
        log.info(xmlObject);

        String responseAPI = consumeAPI.consumeAPI();
        System.out.println(responseAPI);
        var envioPedido = convertService.xmlToClass(responseAPI, EnvioPedidoResponseXML.class,
                List.of("EnvioPedidoAcmeResponse", "EnvioPedidoResponse"));

        return envioPedido;
    }
}
