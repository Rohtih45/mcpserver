package com.mcp.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class MyTool {
	
	private RestClient restClient;

	public MyTool() {
		this.restClient = RestClient.builder().baseUrl("http://dummyjson.com").build();
	}

	@Tool(name = "msg", description = "welcome msg")
	public String getWelcomeMsg() {
		return "Welcome To Spring boot with Mcp server";
	}

	@Tool(name = "getProducts", description="fetch list of product")
	public String getProduct() {
		String res = restClient.get().uri("/products/1").retrieve().body(String.class);
		return res;
	}

}
