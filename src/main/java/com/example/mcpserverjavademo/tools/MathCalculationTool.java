package com.example.mcpserverjavademo.tools;

import org.springframework.stereotype.Component;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.tool.annotation.ToolParam;


@Component
public class MathCalculationTool {

    @McpTool(name = "addMethod", description = "用于两个数字相加")
    public Integer addMethod(@ToolParam(description = "第一个数字", required = true) Integer numberA,
                             @ToolParam(description = "第二个数字", required = true) Integer numberB){
        return numberA+numberB;
    }
}
