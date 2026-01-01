package com.example.serviceb.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

@RestController
public class ServiceBRestController {

	private final DiscoveryClient discoveryClient;
	private final RestClient restClient;

	public ServiceBRestController(DiscoveryClient discoveryClient, RestClient.Builder restClientBuilder) {
		this.discoveryClient = discoveryClient;
		restClient = restClientBuilder.build();
	}

	@Autowired
	RestTemplate restTemplate;

	@GetMapping("helloEureka")
	public String helloWorld() {

		ServiceInstance serviceInstance = discoveryClient.getInstances("servicea").get(0);

		String url = "http://servicea/helloWorld";
		/*String restResponse = restTemplate
				.getForEntity(url, String.class).getBody();
		return restResponse;*/

		String serviceAResponse = restClient.get()
				.uri(serviceInstance.getUri() + "/eurekaClient")
				.retrieve()
				.body(String.class);
		return "<b>Service B: </b>" + serviceAResponse;

	}
}
