package com.evalart.seti.service;

import com.evalart.seti.model.EnvioPedido;
import com.evalart.seti.model.EnvioPedidoResponseXML;
import com.evalart.seti.repository.IConsumeAPI;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

class IBusinessLogicTest {

    @Mock
    private ConvertService convertService;

    @Mock
    private IConsumeAPI consumeAPI;

    @InjectMocks
    private IBusinessLogic businessLogic;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testResponseAPI() {
        EnvioPedido envioPedidoRequest = new EnvioPedido();
        String expectedJson = "{ \"pedido\": \"123\" }";
        String expectedXml = "<pedido>123</pedido>";
        String apiResponseXml = "<response>OK</response>";

        EnvioPedidoResponseXML expectedResponse = new EnvioPedidoResponseXML();

        when(convertService.objectToJson(envioPedidoRequest))
                .thenReturn(expectedJson);

        when(convertService.jsonToXml(expectedJson))
                .thenReturn(expectedXml);

        when(consumeAPI.consumeAPI())
                .thenReturn(apiResponseXml);

        when(convertService.xmlToClass(
                eq(apiResponseXml),
                eq(EnvioPedidoResponseXML.class),
                eq(List.of("EnvioPedidoAcmeResponse", "EnvioPedidoResponse"))
        )).thenReturn(expectedResponse);

        EnvioPedidoResponseXML result = businessLogic.responseAPI(envioPedidoRequest);

        assertNotNull(result);
        assertEquals(expectedResponse, result);
        verify(convertService).objectToJson(envioPedidoRequest);
        verify(convertService).jsonToXml(expectedJson);
        verify(consumeAPI).consumeAPI();
        verify(convertService).xmlToClass(
                apiResponseXml,
                EnvioPedidoResponseXML.class,
                List.of("EnvioPedidoAcmeResponse", "EnvioPedidoResponse")
        );

        verifyNoMoreInteractions(convertService, consumeAPI);
    }
}