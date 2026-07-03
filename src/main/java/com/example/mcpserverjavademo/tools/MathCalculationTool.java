package com.example.mcpserverjavademo.tools;

import org.springframework.stereotype.Component;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Component
public class MathCalculationTool {
    private static final Logger logger = LoggerFactory.getLogger(MathCalculationTool.class);

    @McpTool(name = "addMethod", description = "用于两个数字相加")
    public Integer addMethod(@ToolParam(description = "第一个数字", required = true) Integer numberA,
                             @ToolParam(description = "第二个数字", required = true) Integer numberB){
        logger.info("addMethod called with numberA: {}, numberB: {}", numberA, numberB);
        return numberA+numberB;
    }
}
