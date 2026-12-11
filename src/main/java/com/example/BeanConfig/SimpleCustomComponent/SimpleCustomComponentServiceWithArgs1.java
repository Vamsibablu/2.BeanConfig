package com.example.BeanConfig.SimpleCustomComponent;

import com.example.BeanConfig.SimpleComponent.SimpleComponentInterface;

public class SimpleCustomComponentServiceWithArgs1 implements SimpleCustomComponentInterface {
    private final CustomDummyService1 customDummyService1;
    private final CustomDummyService2 customDummyService2;
    private final String name;

    public SimpleCustomComponentServiceWithArgs1( CustomDummyService1 customDummyService1,CustomDummyService2 customDummyService2,String name){
        this.customDummyService1 = customDummyService1;
        this.customDummyService2 = customDummyService2;
        this.name = name;
    }
    @Override
    public void printBean(){
        System.out.println("simple custom component configured with bean annotation and constructor injection");
    }
}
