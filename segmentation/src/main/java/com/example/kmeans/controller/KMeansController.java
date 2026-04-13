package com.example.kmeans.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/kmeans")
public class KMeansController {

    @RequestMapping(value = "/run", method = {RequestMethod.GET, RequestMethod.POST})
    public String runKMeans() {
        return "K-Means algorithm executed successfully!";
    }
}
