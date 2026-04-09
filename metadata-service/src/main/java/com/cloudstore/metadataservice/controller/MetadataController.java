package com.cloudstore.metadataservice.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/metadata")
public class MetadataController {

    private Map<String, String> data = new HashMap<>();

    @PostMapping
    public String save(@RequestParam String id, @RequestParam String name) {
        data.put(id, name);
        return "Metadata saved";
    }

    @GetMapping("/{id}")
    public String get(@PathVariable String id) {
        return data.getOrDefault(id, "Not found");
    }
}
