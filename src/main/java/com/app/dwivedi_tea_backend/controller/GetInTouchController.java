package com.app.dwivedi_tea_backend.controller;

import com.app.dwivedi_tea_backend.model.ContactRequest;
import com.app.dwivedi_tea_backend.service.GetInTouchService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class GetInTouchController {

    @Autowired
    private GetInTouchService getInTouchService;

    @PostMapping("/contact")
    public void contactForm(@Valid @RequestBody ContactRequest contactRequest){

    }
}
