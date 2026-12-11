package com.example.BeanConfig.SimpleCustomComponent;

public class SimpleCustomComponentServiceWithArgs2 implements SimpleCustomComponentInterface {
        private CustomDummyService1 customDummyService1;
        private CustomDummyService2 customDummyService2;
        private String name;

        // Setter injection for CustomDummyService1
        public void setCustomDummyService1(CustomDummyService1 customDummyService1) {
            this.customDummyService1 = customDummyService1;
        }

        // Setter injection for CustomDummyService2
        public void setCustomDummyService2(CustomDummyService2 customDummyService2) {
            this.customDummyService2 = customDummyService2;
        }

        // Setter injection for name
        public void setName(String name) {
            this.name = name;
        }

        @Override
        public void printBean() {
            System.out.println("Simple custom component with bean annotation and setter injection");
            System.out.println("Name: " + name);
        }
}
