package com.capstone.discovery.service;

import com.capstone.discovery.model.Capstone;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CapstoneServiceTest {

    private CapstoneService service;

    @BeforeEach
    void setUp() {
        // Use a test resource for parsing
        service = new CapstoneService();
        service.loadCapstones("/capstones.csv");
    }

    @Test
    void testLoadCapstones() {
        List<Capstone> capstones = service.getAllCapstones();
        assertFalse(capstones.isEmpty(), "Capstones list should not be empty");
        assertEquals(10, capstones.size(), "Should have 10 capstones from sample data");
    }

    @Test
    void testSearchByTitle() {
        List<Capstone> results = service.search("Traffic");
        assertEquals(1, results.size());
        assertTrue(results.get(0).title().contains("Traffic"));
    }

    @Test
    void testSearchByAuthor() {
        List<Capstone> results = service.search("Jane Doe");
        assertEquals(1, results.size());
        assertEquals("Jane Doe", results.get(0).author());
    }

    @Test
    void testSearchBySupervisor() {
        List<Capstone> results = service.search("Dr. Smith");
        assertEquals(1, results.size());
        assertEquals("Dr. Smith", results.get(0).supervisor());
    }

    @Test
    void testSearchNoResults() {
        List<Capstone> results = service.search("NonExistentProject");
        assertTrue(results.isEmpty());
    }

    @Test
    void testSearchCaseInsensitive() {
        List<Capstone> results = service.search("traffic");
        assertFalse(results.isEmpty());
    }
}
