package com.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

      XmlProvider xmlProvider = new XmlProvider();


        JsonProvider adopter = new XmlConvertIntoJson(xmlProvider);

        //clients interact with the adopter
        String jsonData = adopter.provideJson();
        System.out.println("JSON Data: " + jsonData);


    }
}