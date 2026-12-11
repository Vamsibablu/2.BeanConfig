package com.example.BeanConfig.SimpleComponent;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class SimpleComponentService2 implements SimpleComponentInterface{
    private final DummyService dummyService;

    SimpleComponentService2(DummyService dummyService){
        this.dummyService = dummyService;
    }

    @Override
    public void printBean() {
        System.out.println("simple component with annotations and args");
    }
}
