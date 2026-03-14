package com.seniorproof.web;

import com.seniorproof.session.ScenarioCatalog;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/scenarios")
public class ScenarioController {
    private final ScenarioCatalog scenarioCatalog;

    public ScenarioController(ScenarioCatalog scenarioCatalog) {
        this.scenarioCatalog = scenarioCatalog;
    }

    @GetMapping
    public Object list() {
        return scenarioCatalog.all();
    }
}
