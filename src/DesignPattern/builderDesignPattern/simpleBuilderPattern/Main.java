package DesignPattern.builderDesignPattern.simpleBuilderPattern;

import DesignPattern.builderDesignPattern.simpleBuilderPattern.builder.HttpRequest;
import DesignPattern.builderDesignPattern.simpleBuilderPattern.enums.Method;

public class Main {
    public static void main(String[] args) {
        HttpRequest httpRequest = new HttpRequest.Builder("Http//samarthIsLovable.ac.in")
                .method(Method.GET)
                .body("{}")
                .connectionTimeout(5000L)
                .readTimeout(1000L)
                .authToken("asdfh-8908ehqiuhjaf-48yrqdnf")
                .followRedirect(true)
                .build();
        System.out.println("HttpRequest " + (httpRequest != null));
    }
}
