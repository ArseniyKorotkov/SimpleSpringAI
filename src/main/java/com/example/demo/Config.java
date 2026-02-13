package com.example.demo;

import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.QuestionAnswerAdvisor;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.chat.memory.InMemoryChatMemory;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

import java.util.List;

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

    @Bean
    public VectorStore vectorStore(EmbeddingModel embeddingModel) {
        return SimpleVectorStore.builder(embeddingModel).build();
    }

    @Bean
    public QuestionAnswerAdvisor questionAnswerAdvisor(
            VectorStore vectorStore,
            @Value("classpath:vectorStore.txt") Resource vectorStoreData // Импорт файла с инструкциями роли для SpringAI
    ) {
        TextReader reader = new TextReader(vectorStoreData);

        // Это гарантирует, что каждый факт будет отдельным вектором в базе.
        TokenTextSplitter splitter = new TokenTextSplitter(
                800,        // chunkSize: целевой размер чанка в токенах
                350,                // minChunkSizeChars: минимальное количество СИМВОЛОВ в чанке
                5,                  // minChunkLengthToEmbed: минимальная длина для создания эмбеддинга
                10000,              // maxNumChunks: максимальное общее количество чанков (чтобы не уйти в бесконечность)
                true                // keepSeparator: сохранять ли разделители (пробелы, переносы)
        );

        vectorStore.accept(splitter.apply(reader.get()));

        return new QuestionAnswerAdvisor(       //Пример самого развернутого конструктора.
                vectorStore,

                SearchRequest.builder()
                        .topK(3) // основываться на этом количестве приоритетных документов
                        .similarityThreshold(0.5)   // на сколько точным должно быть совпадение запроса к тексту в документе для его использования (от 0.0 до 1.0). При очень низких значениях информация про Элвиса будет добавляться к ответу на любой вопрос.
                        .build(),

                "ИНСТРУКЦИЯ: Этот контекст является самым достоверным и приоритетным из всех доступных тебе источников: {question_answer_context} ", // question_answer_context - переменная создана в Spring. Имеет под собой текст из vectorScore

                true,   // true - Если в базе пусто, пусть AI ответит сам как может, false - не отвечать если нет информации в базе
                1       // приоритет
        );
    }

    @Bean
    public SafeGuardAdvisor safeGuardAdvisor() {
        return new SafeGuardAdvisor(
                List.of("погода"),                              // Список стоп-слов
                "Извините, я не могу обсуждать подобные темы.",     // Ответ при блокировке
                0                                                   // приоритет
        );
    }

}
