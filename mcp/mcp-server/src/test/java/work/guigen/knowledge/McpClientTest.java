package work.guigen.knowledge;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.modelcontextprotocol.client.McpClient;
import io.modelcontextprotocol.client.McpSyncClient;
import io.modelcontextprotocol.client.transport.ServerParameters;
import io.modelcontextprotocol.client.transport.StdioClientTransport;
//import io.modelcontextprotocol.json.jackson.JacksonMcpJsonMapper;
import io.modelcontextprotocol.json.jackson.JacksonMcpJsonMapper;
import io.modelcontextprotocol.spec.McpSchema;

import java.util.Map;

public class McpClientTest {
    public static void main(String[] args) {
        McpSyncClient client = createClient();

        McpSchema.ListToolsResult toolsList = client.listTools();
        System.out.println(toolsList);


        // Call a tool
        McpSchema.CallToolResult result = client.callTool(
                new McpSchema.CallToolRequest("getWeather",
                        Map.of("city", "南京"))
        );
        System.out.println(result);


        client.closeGracefully();
    }

    public static McpSyncClient createClient() {
//        String jarPath = "C:/workspaces/IdeaProjects/testland/mcp/mcp-server/target/mcp-server-1.0-SNAPSHOT.jar";
        String jarPath = "C:/workspaces/IdeaProjects/testland/mcp/mcp-server/target/mcp-server-3.5.8.jar";
        ServerParameters stdioParams = ServerParameters.builder("java")
                .args("-jar", jarPath)
                .build();
        StdioClientTransport stdioTransport = new StdioClientTransport(stdioParams, new JacksonMcpJsonMapper(new ObjectMapper()));
        return McpClient.sync(stdioTransport).build();
    }

}
