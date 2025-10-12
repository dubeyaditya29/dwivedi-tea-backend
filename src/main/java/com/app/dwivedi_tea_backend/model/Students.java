package com.app.dwivedi_tea_backend.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data  // This generates getters, setters, toString, equals, hashCode
@AllArgsConstructor
@NoArgsConstructor
public class Students {
    String name;
    int age;
}
