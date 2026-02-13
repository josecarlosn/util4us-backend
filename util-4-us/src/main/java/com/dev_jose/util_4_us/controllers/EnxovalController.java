package com.dev_jose.util_4_us.controllers;

import com.dev_jose.util_4_us.business.EnxovalServices;
import com.dev_jose.util_4_us.infrastructure.entities.Enxoval;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/enxoval")

public class EnxovalController {
    private final EnxovalServices enxovalService;

    public EnxovalController(EnxovalServices enxovalService) {
        this.enxovalService = enxovalService;
    }

    @CrossOrigin(origins = "*", allowedHeaders = "*")
    @GetMapping("tasks")
    List<Enxoval> listTasks(){
        return enxovalService.listEnxovalItems();
    }
}
