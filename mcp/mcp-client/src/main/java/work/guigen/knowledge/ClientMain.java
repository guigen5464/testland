package work.guigen.knowledge;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.modelcontextprotocol.client.McpClient;
import io.modelcontextprotocol.client.McpSyncClient;
import io.modelcontextprotocol.client.transport.ServerParameters;
import io.modelcontextprotocol.client.transport.StdioClientTransport;
import io.modelcontextprotocol.json.jackson.JacksonMcpJsonMapper;
import io.modelcontextprotocol.spec.McpClientTransport;
import io.modelcontextprotocol.spec.McpSchema;

import java.time.Duration;
import java.util.Map;

public class ClientMain {
    public static void main(String[] args) {
        String jarPath = "C:/workspaces/IdeaProjects/testland/mcp/mcp-server/target/mcp-server-1.0-SNAPSHOT.jar";
        ServerParameters stdioParams = ServerParameters.builder("java")
                .args("-jar", jarPath)
                .build();
        McpClientTransport stdioTransport = new StdioClientTransport(stdioParams, new JacksonMcpJsonMapper(new ObjectMapper()));
        McpSyncClient client = McpClient.sync(stdioTransport)
//                .requestTimeout(Duration.ofSeconds(60))
                .build();

        // List available tools
        McpSchema.ListToolsResult tools = client.listTools();
        System.out.println(tools);

        // Call a tool
        McpSchema.CallToolResult result = client.callTool(
                new McpSchema.CallToolRequest("getWeather",
                        Map.of("city", "南京"))
        );
        System.out.println(result);

        // List and read resources
        McpSchema.ListResourcesResult resources = client.listResources();
        McpSchema.ReadResourceResult resource = client.readResource(
                new McpSchema.ReadResourceRequest("resource://uri")
        );

        // List and use prompts
        McpSchema.ListPromptsResult prompts = client.listPrompts();
        McpSchema.GetPromptResult prompt = client.getPrompt(
                new McpSchema.GetPromptRequest("greeting", Map.of("name", "Spring"))
        );

        // Add/remove roots
        client.addRoot(new McpSchema.Root("file:///path", "description"));
        client.removeRoot("file:///path");

        // Close client
        client.closeGracefully();
    }
}

