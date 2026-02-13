1. <details>
   <summary>initial commit</summary>

   Создал Spring проект по инструкции https://spring.io/quickstart
   
   </details>

2. <details>
   <summary>connect with SpringAI</summary>
   
   1. Добавил зависимость "org.springframework.ai" из репозитория "Spring Milestones"
   2. Зарегистрировался на сайте https://console.groq.com/ через рабочую почту.
   3. На сайте https://console.groq.com/keys создал API key.
   4. Добавил ссылку, название языковой модели и API key в файл "src/main/resources/application.properties"
   5. Изменил версию Spring в pom.xml(с 4.0.2 на 3.4.6) так как работа с языковыми моделями поддерживается только в стабильных версиях Spring.
   6. Добавил ChatClient в com/example/demo/DemoApplication.java. Подробности описал комментариями в коде
   
   Обращаю внимание, что переключиться на любую другую нейросеть можно изменив значения в файле "src/main/resources/application.properties".

   Эта концепция, когда для смены модели не надо переписывать код, называется Model Interchangeability (Взаимозаменяемость моделей).

   </details>

3. <details>
   <summary>springAI personality</summary>

   1. Создал файл с инструкциями персонализации "personAI.st". 
      Формат ".st" является эталоном для выполнения этой задачи. 
      В данном формате допускается использование placeholder в формате **{key}**, которые можно заполнить из кода
   
   2. Добавил эти инструкции в chatClient.
   
      Нюансы добавления:

      - defaultSystem - метод в chatClient.builder (будет добавлен автоматически во все создаваемые prompt) 
      - system - метод в chatClient.prompt().builder (будет добавлен только в конкретный prompt)
      - Записи "defaultSystem(personAI)" и "defaultSystem(s -> s.text(personAI))" эквивалентны
      - defaultSystem и system перезаписываю сами себя, но system дополняет defaultSystem если system не изменяет напрямую данные внесенные из defaultSystem
      
   3. Заменил placeholder в файле персонализации на переменную запроса
   
   Под капотом разница в том, что инструкции из personAI.st записываются в файл запроса как метаданные, а пользовательские остаются частью запроса

   Концепция Prompt Templates (Шаблоны подсказок)

   </details>