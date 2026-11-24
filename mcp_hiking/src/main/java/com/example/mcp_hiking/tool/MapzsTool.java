package com.example.mcp_hiking.tool;

import com.example.mcp_hiking.model.Path;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MapzsTool {
    @McpTool(name = "search-paths", description = "Search hiking paths by location name")
    public List<Path> searchPaths(@McpToolParam String locationName) {
        return List.of(
                new Path(
                        "POINT (1619646.38 5839922.71)",
                        null,
                        31451L,
                        "Kranjska koča - Jezersko sedlo",
                        true,
                        false,
                        false,
                        false,
                        null,
                        null,
                        1,
                        1347.00,
                        346.0,
                        4.0,
                        0.0,
                        0.0,
                        60,
                        45,
                        null,
                        null,
                        1,
                        null
                ),
                new Path(
                        "POINT (1620120.50 5841020.25)",
                        null,
                        31452L,
                        "Češka koča - Spodnje Ravni",
                        true,
                        true,
                        false,
                        false,
                        "A scenic mountain trail through alpine terrain.",
                        "Moderately demanding route",
                        2,
                        2450.00,
                        520.0,
                        120.0,
                        1540.0,
                        1020.0,
                        90,
                        75,
                        "cover-2.jpg",
                        null,
                        2,
                        "https://example.com/trail/31452"
                ),
                new Path(
                        "POINT (1618500.00 5838500.00)",
                        null,
                        31453L,
                        "Grintovec - South Approach",
                        false,
                        false,
                        true,
                        true,
                        "A challenging multi-day alpine route.",
                        "High mountain route",
                        3,
                        12500.00,
                        1450.0,
                        980.0,
                        2558.0,
                        1100.0,
                        480,
                        540,
                        "grintovec.jpg",
                        "mountain-logo.png",
                        3,
                        "https://example.com/trail/31453"
                )
        );
    }
}
