package com.example.BeanConfig.SimpleCustomComponent;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Qualifier("cds3")
public class CustomDummyService3 implements CustomDummyService{
    @Override
    public void printBean(){
        System.out.println("custom dummy service 3");
    }
}
