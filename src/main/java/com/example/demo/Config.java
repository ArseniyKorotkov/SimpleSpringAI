package com.example.demo;

import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.InMemoryChatMemory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Config {

    @Bean
    public MessageChatMemoryAdvisor messageChatMemoryAdvisor()  {
        return new MessageChatMemoryAdvisor(//Пример самого развернутого конструктора.
                new InMemoryChatMemory(),   // хранилище сообщений
                "none",                     // id пользователя по умолчанию (обычно игнорируется)
                10,                         // количество последних сообщений для выгрузки контекста
                2                           // приоритет
        );
    }

}
