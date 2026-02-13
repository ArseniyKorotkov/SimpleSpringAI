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
