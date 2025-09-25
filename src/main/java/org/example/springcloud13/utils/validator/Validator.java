package org.example.springcloud13.utils.validator;

public class Validator {
    public static void validateInt(Long id, String message){
        if(id<0){
            throw new IllegalArgumentException(message);
        }
    }
}
