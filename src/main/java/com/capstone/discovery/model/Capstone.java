package com.capstone.discovery.model;

public record Capstone(
    int id,
    String title,
    String author,
    String supervisor,
    int year,
    String abstractText,
    String link,
    String location
) {}
