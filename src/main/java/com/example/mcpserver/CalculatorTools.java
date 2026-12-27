package com.example.mcpserver;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

@Component
public class CalculatorTools {

    @McpTool(name = "add_numbers", description = "Add two numbers and return their sum.")
    public double add(
            @McpToolParam(description = "First number", required = true) double first,
            @McpToolParam(description = "Second number", required = true) double second) {
        return first + second;
    }

    @McpTool(name = "multiply_numbers", description = "Multiply two numbers and return their product.")
    public double multiply(
            @McpToolParam(description = "First number", required = true) double first,
            @McpToolParam(description = "Second number", required = true) double second) {
        return first * second;
    }
}
