package com.example.actuator;

import java.util.Map;

import org.springframework.boot.actuate.endpoint.annotation.Endpoint;
import org.springframework.boot.actuate.endpoint.annotation.ReadOperation;
import org.springframework.kafka.config.KafkaListenerEndpointRegistry;
import org.springframework.kafka.listener.MessageListenerContainer;
import org.springframework.stereotype.Component;


@Component
@Endpoint(id="kafka-status")
public class KafkaStatusEndPoint {
	 private final KafkaListenerEndpointRegistry registry;

	  public KafkaStatusEndPoint(KafkaListenerEndpointRegistry reg)
	  {
		  registry=reg;
	  }

	  @ReadOperation
	  public Map<String, Object> status()
	  {
		  boolean running= registry.getListenerContainers().stream().anyMatch(MessageListenerContainer::isRunning);
		  return Map.of( "consumer", "employee-consumer",
                "running", running);
	  }

}
