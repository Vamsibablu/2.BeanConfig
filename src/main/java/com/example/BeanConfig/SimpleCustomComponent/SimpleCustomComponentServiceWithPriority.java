package com.example.BeanConfig.SimpleCustomComponent;

public class SimpleCustomComponentServiceWithPriority {
    private CustomDummyService customDummyService;
    public SimpleCustomComponentServiceWithPriority(CustomDummyService customDummyService){
        this.customDummyService = customDummyService;
    }

    public void printBean(){
        customDummyService.printBean();
    }

}
