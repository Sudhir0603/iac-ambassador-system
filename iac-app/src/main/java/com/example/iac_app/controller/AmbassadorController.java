package com.example.iac_app.controller;

import com.example.iac_app.model.Ambassador;
import com.example.iac_app.service.AmbassadorService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ambassador")
public class AmbassadorController {

    private final AmbassadorService service;
    @GetMapping("/dashboard/{refCode}")
    public int getCount(@PathVariable String refCode) {
        return service.getCount(refCode);
    }
    public AmbassadorController(AmbassadorService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public Ambassador register(@RequestBody Ambassador ambassador) {
        return service.register(ambassador);
    }


}