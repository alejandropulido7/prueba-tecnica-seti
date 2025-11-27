package com.evalart.seti.service;

import java.util.List;

public interface ConvertService {

    String xmlToJson(String xml);
    String jsonToXml(String json);
    String objectToJson(Object object);
    <T> T xmlToClass(String xml, Class<T> targetClass, List<String> data);
}
