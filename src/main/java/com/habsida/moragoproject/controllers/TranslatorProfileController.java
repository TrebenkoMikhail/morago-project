package com.habsida.moragoproject.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/translators")
public class TranslatorProfileController {

    @GetMapping
    public String translator() {
        return "Hello Translator!";
    }

}
