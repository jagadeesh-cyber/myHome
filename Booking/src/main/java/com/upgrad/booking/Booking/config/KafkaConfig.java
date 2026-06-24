package com.upgrad.booking.Booking.config;

import java.util.Properties;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.Producer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaConfig {

	@Bean
	public Producer<String, String> setUpKafkaProperties() {
		Properties properties = new Properties();
		String kafkaServer = "ec2-52-73-140-131.compute-1.amazonaws.com:9092";
		properties.put("bootstrap.servers", kafkaServer);
		properties.put("acks", "all");
		properties.put("retries", 0);
		properties.put("linger.ms", 0);
		properties.put("partitioner.class", "org.apache.kafka.clients.producer.internals.DefaultPartitioner");
		properties.put("key.serializer", "org.apache.kafka.common.serialization.StringSerializer");
		properties.put("value.serializer", "org.apache.kafka.common.serialization.StringSerializer");
		properties.put("request.timeout.ms", 30000);
		properties.put("timeout.ms", 30000);
		properties.put("max.in.flight.requests.per.connection", 5);
		properties.put("retry.backoff.ms", 5);

		Producer<String, String> producer = new KafkaProducer<>(properties);
		return producer;
	}

}
