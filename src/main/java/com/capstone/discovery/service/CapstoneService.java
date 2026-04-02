package com.capstone.discovery.service;

import com.capstone.discovery.model.Capstone;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CapstoneService {

    private final List<Capstone> capstones = new ArrayList<>();

    public void loadCapstones(String resourcePath) {
        capstones.clear();
        try (InputStream is = getClass().getResourceAsStream(resourcePath)) {
            if (is == null) {
                throw new RuntimeException("Resource not found: " + resourcePath);
            }
            try (BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
                // Skip header
                String line = br.readLine();
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
                    if (parts.length >= 7) {
                        int id = Integer.parseInt(parts[0].trim());
                        String title = parts[1].trim();
                        String author = parts[2].trim();
                        String supervisor = parts[3].trim();
                        int year = Integer.parseInt(parts[4].trim());
                        String abstractText = parts[5].trim().replace("\"", "");
                        String link = parts[6].trim();
                        String location = parts.length >= 8 ? parts[7].trim() : "N/A";

                        capstones.add(new Capstone(id, title, author, supervisor, year, abstractText, link, location));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Capstone> getAllCapstones() {
        return new ArrayList<>(capstones);
    }

    public List<Capstone> search(String query) {
        if (query == null || query.isBlank()) {
            return getAllCapstones();
        }
        String lowerQuery = query.toLowerCase();
        
        // Prioritize exact ID match
        List<Capstone> idMatch = capstones.stream()
                .filter(c -> String.valueOf(c.id()).equals(query))
                .collect(Collectors.toList());
        if (!idMatch.isEmpty()) {
            return idMatch;
        }

        return capstones.stream()
                .filter(c -> c.title().toLowerCase().contains(lowerQuery) ||
                             c.author().toLowerCase().contains(lowerQuery) ||
                             c.supervisor().toLowerCase().contains(lowerQuery) ||
                             String.valueOf(c.year()).contains(lowerQuery))
                .collect(Collectors.toList());
    }
}
