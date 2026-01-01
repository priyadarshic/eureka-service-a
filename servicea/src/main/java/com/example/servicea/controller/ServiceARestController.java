package com.example.servicea.controller;

import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@RestController
public class ServiceARestController {

	private final DiscoveryClient discoveryClient;
	private final RestClient restClient;

	public ServiceARestController(DiscoveryClient discoveryClient, RestClient.Builder restClientBuilder) {
		this.discoveryClient = discoveryClient;
		restClient = restClientBuilder.build();
	}

	@GetMapping("/helloWorld")
	public String helloWorld() {
		return "Hello world from <b>Service A! </b>";
	}

	@GetMapping("/eurekaClient")
	public String getEureka()
	{
		// Get app Instance from Eureka using Service Discovery (DiscoveryClient)
		ServiceInstance serviceInstance = discoveryClient.getInstances("eureka-client").get(0);

		String eurekaResponse;
		try {
			eurekaResponse = restClient.get()
					.uri(serviceInstance.getUri() + "/getEureka")
					.retrieve()
					.body(String.class);
		}
		catch (Exception e) {
			return "<b> Service A: </b> Failed to call Eureka Client - " + e.getMessage();
		}


		return "<b> Service A: </b>" + eurekaResponse;

	}

}
