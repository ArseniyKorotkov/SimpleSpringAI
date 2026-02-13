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

4. <details>
   <summary>advisors</summary>

   Создал класс Config для создания Bean. Их много (около 10), разобрал некоторые (Выбрал самые интересные для текущего уровня).

   Для каждого разбираемого advisor создан Bean и экземпляр добавлен в defaultAdvisors. 

   -  MessageChatMemoryAdvisor: Управление распределением чатов. 
   
      -  По умолчанию все запросы идут в один чат из-за чего контекст запросов смешивается. 
      За счет MessageChatMemoryAdvisor чаты разделяются по id, который контролирует разработчик со своей стороны
   
   -  QuestionAnswerAdvisor: Предоставление дополнительного информационного контекста.
   
      -  В pom.xml добавлена зависимость "spring-ai-transformers-spring-boot-starter" для преобразования текста в векторы (Вектор — это «цифровой отпечаток» смысла текста. Если два вектора похожи по числам, значит, и тексты похожи по смыслу)
      -  В pom.xml добавлена конфигурация --enable-native-access=ALL-UNNAMED. (не имеет прямого отношения) 
         Библиотека содержит си код добавленный при помощи JNI. 
         Java планирует сделать библиотеки с JNI недоступными по умолчанию без специального (как здесь) разрешения. 
         Пока что просто показывает warning 
      -  Создан файл vectorStore.txt содержащий в себе контекстную информацию. 
         Если она противоречит известным фактам, то нужно убеждать нейросеть в правоте этих данных (обманывать ее)
      -  TokenTextSplitter - я не углублялся. Служит для разбиения файла на части для облегчения работы AI с большим объемом информации

   -  SafeGuardAdvisor: Отслеживание нежелательных тем для обсуждения

   Приоритет в advisors выставляется по градации от 0 до условной бесконечности, где 0 - самое приоритетное значение. 
   Влияет на то, какой из них будет использован первым.
 
   Так же как и Prompt Templates может добавляться в сам chatClient.defaultAdvisors(), так и в chatClient.prompt().advisors(), но при этом дополняя (не затирая) defaultAdvisors

   </details>