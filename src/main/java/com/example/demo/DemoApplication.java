package com.example.demo;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DemoApplication {

	private final ChatClient chatClient;

	// Экземпляр builder класса ChatClient.Builder создается самим Spring, но только стабильными версиями.
	// Новые и промежуточные не знают как это сделать из-за чего код падает с ошибкой при запуске
	public DemoApplication(
			ChatClient.Builder builder
	) {
		this.chatClient = builder
				.build();
	}

	// Метод создан был изначально в Spring Builder для запуска Spring
	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	// Тестовый url работы Spring
	@GetMapping("helloPage")
	public String hello() {
		return "Hello, World!";
	}

	// Тестовый url работы SpringAI
	// Пример для запуска http://localhost:8080/chat?message=привет
	@GetMapping("/chat")
	public String chat(String message) {
		if (message == null || message.isBlank()) {
			return "Введите ваш запрос";
		}

		String answer =
				chatClient.prompt()		// Подготовь запрос
						.user(message)	// Впиши туда сообщение
						.call()			// Подготовь все предоставленные инструкции к отправке с запросом
						.content();		// Отправь запрос без автоматического добавления дополнительных инструкций ожидая получить только текстовый ответ от AI

		return "<pre>%s</pre>".formatted(answer);
	}

}
