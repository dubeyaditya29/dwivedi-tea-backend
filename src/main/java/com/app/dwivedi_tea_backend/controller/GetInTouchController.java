package com.app.dwivedi_tea_backend.controller;

import com.app.dwivedi_tea_backend.model.ContactRequest;
import com.app.dwivedi_tea_backend.model.Students;
import com.app.dwivedi_tea_backend.service.GetInTouchService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/")
public class GetInTouchController {

    @Autowired
    private GetInTouchService getInTouchService;

    @PostMapping("/contact")
    public void contactForm(@Valid @RequestBody ContactRequest contactRequest){

    }

    @GetMapping("/stds")
    public List<Students> getStudents(){

        Students s1 = new Students("Aditya",29);
        Students s2 = new Students("Sourav",30);
        return new ArrayList<>(List.of(s1, s2));
    }
}
