package com.example.BeanConfig.SimpleCustomComponent;

public class SimpleCustomComponentService implements SimpleCustomComponentInterface {
    @Override
    public void printBean(){
        System.out.println("simple custom component configured with bean annotation");
    }
}
