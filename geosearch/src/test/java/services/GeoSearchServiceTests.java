package services;

import org.example.services.GeminiService;
import org.example.services.GeosearchService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GeoSearchServiceTests {
    GeosearchService geosearchService;
    GeminiService geminiService;

    @BeforeEach
    public void setUp() throws Exception {
        geosearchService = new GeosearchService();
        geminiService = new GeminiService();
    }

    @Test
    public void testGeoSearch() throws Exception {
        String response = geosearchService.searchLocations("test");
        System.out.println(response);

        String summary = geminiService.getAnswer(response);

        System.out.println(summary);
    }

}
