# Spring AI MCP Server Sample

A small Spring Boot MCP server that exposes addition and multiplication tools over Streamable HTTP. It does not need an OpenAI key; an MCP client can discover and call the tools.

## Requirements

- Java 21+
- Maven 3.6.3+

## Run

From this project directory:

```powershell
mvn spring-boot:run
```

The MCP endpoint is `http://localhost:8082/mcp`.

## Connect an MCP client

Configure the client to use a Streamable HTTP MCP server at `http://localhost:8082/mcp`. The server advertises these tools:

- `add_numbers(first, second)`
- `multiply_numbers(first, second)`

For example, ask a connected client: “Use the calculator server to multiply 12 by 7.”

The server listens on the local application port. Before exposing it beyond your machine, add authentication and authorization at the server or network boundary; the HTTP MCP starter does not secure the endpoint by itself.

## Implementation

`CalculatorTools` uses `@McpTool` and `@McpToolParam`. Spring AI's MCP server starter scans these methods and registers them as MCP tools. The server uses Spring AI 2.1.0, Spring Boot 4.2.0, and the recommended Streamable HTTP protocol.
