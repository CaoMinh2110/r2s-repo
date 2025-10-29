package session01.lab02;

import common.ErrorMessage;

import java.util.HashMap;
import java.util.Map;

public class Student {
    String id;
    String name;
    int age;
    String address;
    String gender;
    String email;

    void setId (String id){
        this.id = id;
    }

    public void setName(String name) {
        Map<String, String> mapValue = new HashMap<>();
        mapValue.put("field", "Student name");

        if (name.isEmpty())
            throw new RuntimeException(ErrorMessage.EMPTY_FIELD.getMessage(mapValue));

        this.name = name;
    }

    public void setAge(int age) {
        Map<String, String> mapValue = new HashMap<>();
        mapValue.put("field", "Student age");
        mapValue.put("min", "18");

        if (age < 18)
            throw new RuntimeException(ErrorMessage.VALUE_BELOW_MINIMUM.getMessage(mapValue));

        this.age = age;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setGender(String gender) {
        Map<String, String> mapValue = new HashMap<>();
        mapValue.put("field", "Student gender");
        mapValue.put("value", "male or female");

        if (!gender.equalsIgnoreCase("male") &&
               !gender.equalsIgnoreCase("female"))
            throw new RuntimeException(ErrorMessage.REQUIRED_VALUE.getMessage(mapValue));

        this.gender = gender;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
