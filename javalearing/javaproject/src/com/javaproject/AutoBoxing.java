package com.javaproject;

public class AutoBoxing {
    public static void main(String[] args) {
        
        int primitiveValue = 100;

        
        Integer objectValue = primitiveValue;

        
        int unboxedValue = objectValue;

       
        System.out.println("Primitive int value: " + primitiveValue);
        System.out.println("Integer object value: " + objectValue);
        System.out.println("Unboxed int value: " + unboxedValue);
    }
}
