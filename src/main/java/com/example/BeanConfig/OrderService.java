package com.example.BeanConfig;

import com.example.BeanConfig.SimpleComponent.SimpleComponentInterface;
import com.example.BeanConfig.SimpleCustomComponent.SimpleCustomComponentInterface;
import com.example.BeanConfig.SimpleCustomComponent.SimpleCustomComponentServiceWithPriority;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
    private final SimpleComponentInterface simpleComponent;
    private final SimpleCustomComponentInterface simpleCustomComponent;
    private final SimpleCustomComponentServiceWithPriority simpleCustomComponentServiceWithPriority;
    OrderService(SimpleComponentInterface simpleComponent, @Qualifier("sccswa2") SimpleCustomComponentInterface simpleCustomComponent,SimpleCustomComponentServiceWithPriority simpleCustomComponentServiceWithPriority){
        this.simpleComponent = simpleComponent;
        this.simpleCustomComponent = simpleCustomComponent;
        this.simpleCustomComponentServiceWithPriority = simpleCustomComponentServiceWithPriority;
    }

    public void executeOrderService(){
        simpleComponent.printBean();
        simpleCustomComponent.printBean();
        simpleCustomComponentServiceWithPriority.printBean();
    }
}
