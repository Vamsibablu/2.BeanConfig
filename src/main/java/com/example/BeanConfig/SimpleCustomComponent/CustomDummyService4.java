package com.example.BeanConfig.SimpleCustomComponent;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("cds4")
public class CustomDummyService4 implements CustomDummyService{
    @Override
    public void printBean(){
        System.out.println("custom dummy service 4");
    }
}
