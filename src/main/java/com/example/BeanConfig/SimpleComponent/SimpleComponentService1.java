package com.example.BeanConfig.SimpleComponent;

import org.springframework.stereotype.Component;

@Component
public class SimpleComponentService1 implements SimpleComponentInterface {
    @Override
    public void printBean(){
        System.out.println("simple component with annotation");
    }
}
