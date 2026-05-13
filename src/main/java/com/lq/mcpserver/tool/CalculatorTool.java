package com.lq.mcpserver.tool;


import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;

@Component
public class CalculatorTool {

    @McpTool(description = "两个整数相加")
    public int add(int a, int b) {
        return a + b;
    }

    @McpTool(description = "两个整数相乘")
    public int multiply(int a, int b) {
        return a * b;
    }
}