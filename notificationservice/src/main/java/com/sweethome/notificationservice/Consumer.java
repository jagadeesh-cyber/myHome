package com.sweethome.notificationservice;

import java.time.Duration;
import java.util.Arrays;
import java.util.Properties;
import java.util.Set;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;

public class Consumer {

	public static void main(String[] args) {
		// Consumer Properties
		String kafkaServer = "ec2-user@ec2-52-73-140-131.compute-1.amazonaws.com:9092";
		Properties props = new Properties();
		props.setProperty("bootstrap.servers", kafkaServer);
		props.setProperty("group.id", "sweethome");
		props.setProperty("enable.auto.commit", "true");
		props.setProperty("auto.commit.interval.ms", "5000");
		props.setProperty("key.deserializer", "org.apache.kafka.common.serialization.StringDeserializer");
		props.setProperty("value.deserializer", "org.apache.kafka.common.serialization.StringDeserializer");
		KafkaConsumer<String, String> consumer = new KafkaConsumer<>(props);
		consumer.subscribe(Arrays.asList("message"));

		// Prints the topic subscription list
		Set<String> subscribedTopics = consumer.subscription();
		subscribedTopics.stream().forEach(System.out::println);

		try {
			while (true) {
				ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(100));
				for (ConsumerRecord<String, String> record : records)
					System.out.println(record.value());
			}
		} finally {
			consumer.close();
		}

	}

}
