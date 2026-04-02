package com.capstone.discovery;

import com.capstone.discovery.service.CapstoneService;
import com.fasterxml.jackson.databind.ObjectMapper;
import static spark.Spark.*;

public class App {
    private static final CapstoneService service = new CapstoneService();
    private static final ObjectMapper mapper = new ObjectMapper();
    private static boolean running = false;

    public static void main(String[] args) {
        if (running) return;
        
        port(8080);
        running = true;

        // Load data on startup
        service.loadCapstones("/capstones.csv");

        // Static files (frontend)
        staticFiles.location("/public");

        // REST API Endpoints
        get("/api/capstones", (req, res) -> {
            res.type("application/json");
            return mapper.writeValueAsString(service.getAllCapstones());
        });

        get("/api/search", (req, res) -> {
            res.type("application/json");
            String query = req.queryParams("q");
            return mapper.writeValueAsString(service.search(query));
        });

        // Redirects to support Listing 2 paths
        get("/", (req, res) -> {
            res.redirect("/index.html");
            return null;
        });

        get("/search", (req, res) -> {
            res.redirect("/index.html");
            return null;
        });

        System.out.println("Capstone Discovery App started at http://localhost:8080");
        
        // Wait for it to be ready
        awaitInitialization();
    }
}
