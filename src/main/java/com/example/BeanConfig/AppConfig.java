package com.example.BeanConfig;

import com.example.BeanConfig.SimpleCustomComponent.*;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan("com.example.BeanConfig")
public class AppConfig {

    @Bean
    @Primary
    public SimpleCustomComponentService createSimpleCustomComponent(){
        return new SimpleCustomComponentService();
    }



    @Bean
    public CustomDummyService2 createCustomDummyService2(){
        return new CustomDummyService2();
    }

    @Bean
    @Qualifier("sccswa1")
    public SimpleCustomComponentServiceWithArgs1 createSimpleCustomComponentWithArgs1(CustomDummyService1 customDummyService1, CustomDummyService2 customDummyService2){
        return new SimpleCustomComponentServiceWithArgs1(customDummyService1,customDummyService2,"dummy name");
    }

    @Bean
    @Qualifier("sccswa2")
    public SimpleCustomComponentServiceWithArgs2 createSimpleCustomComponentWithArgs2(CustomDummyService1 customDummyService1, CustomDummyService2 customDummyService2){
        SimpleCustomComponentServiceWithArgs2 simpleCustomComponentServiceWithArgs2 = new SimpleCustomComponentServiceWithArgs2();
        simpleCustomComponentServiceWithArgs2.setCustomDummyService1(customDummyService1);
        simpleCustomComponentServiceWithArgs2.setCustomDummyService2(customDummyService2);
        simpleCustomComponentServiceWithArgs2.setName("dummy name");
        return simpleCustomComponentServiceWithArgs2;
    }

    @Bean
    public SimpleCustomComponentServiceWithPriority createSimpleCustomComponentWithPriority(@Qualifier("cds4") CustomDummyService customDummyService){
        return new SimpleCustomComponentServiceWithPriority(customDummyService);
    }
}
