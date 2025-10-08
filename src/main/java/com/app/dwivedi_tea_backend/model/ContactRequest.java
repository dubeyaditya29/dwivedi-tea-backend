package com.app.dwivedi_tea_backend.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ContactRequest {

    private String name;
    private String email;
    private Integer phone;
    private InterestEnum interestEnum;
    private String message;
    private HearAboutUsEnum hearAboutUsEnum;

}
