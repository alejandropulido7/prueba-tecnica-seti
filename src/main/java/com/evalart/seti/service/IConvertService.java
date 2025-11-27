package com.evalart.seti.service;

import com.evalart.seti.model.BussinessException;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.dataformat.xml.XmlMapper;

import java.util.List;

@Log4j2
@Service
@RequiredArgsConstructor
public class IConvertService implements ConvertService{

    private final ObjectMapper jsonMapper = new ObjectMapper();
    private final XmlMapper xmlMapper = new XmlMapper();

    @Override
    public String xmlToJson(String xml) {
        try{
            Object xmlObject = xmlMapper.readValue(xml, Object.class);
            return jsonMapper.writeValueAsString(xmlObject);
        } catch (Exception e) {
            throw new BussinessException("No es posible convertir a XML: "+ e.getMessage());
        }
    }

    @Override
    public String jsonToXml(String json) {
        try {
            Object jsonObject = jsonMapper.readValue(json, Object.class);
            return xmlMapper.writeValueAsString(jsonObject);
        } catch (JacksonException e) {
            throw new BussinessException("No es posible convertir a JSON: "+ e.getMessage());
        }
    }

    @Override
    public String objectToJson(Object object) {
        try{
           return jsonMapper.writeValueAsString(object);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public <T> T xmlToClass(String xml, Class<T> targetClass, List<String> data ){
        log.info("Convirtiendo XML a JSON...");
        var toJson = xmlToJson(xml);
        JsonNode root = jsonMapper.readTree(toJson);

        JsonNode requestNode = root.path("Body");

        for(String item: data){
            requestNode = requestNode.path(item);
        }

        log.info("Convirtiendo JSON a Objeto...");

        return jsonMapper.treeToValue(requestNode, targetClass);

    }
}
