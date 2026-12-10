package com.structurizr.mcp;

import com.structurizr.util.Version;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.stereotype.Service;

@Service
public class VersionTools extends AbstractExportTools {

    private static final Log log = LogFactory.getLog(VersionTools.class);

    @McpTool(
            name = "version",
            description = "Gets version information",
            title = "Gets version information"
    )
    public String version() {
        return new Version().getBuildNumber();
    }

}