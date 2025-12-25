package com.example;
//Create the Adopter
public class XmlConvertIntoJson implements JsonProvider {

    XmlProvider xmlProvider;

    public XmlConvertIntoJson(XmlProvider xmlProvider) {
        this.xmlProvider = xmlProvider;
    }


    @Override
    public String provideJson() {
        // Convert XML to JSON and return
        String xmlData = xmlProvider.provideXml();

        //Assume conversion logic here
        String jsonData = "{\"data\":\"Hello, world!\"}";

        return jsonData;
    }
}


