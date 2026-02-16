package com.example.demo;


import org.springframework.ai.tool.annotation.Tool;

import java.util.HashMap;
import java.util.Map;

public class ToolsAI {

    @Tool(description = "Вычисляет произведение двух чисел (умножение). Принимает два множителя a и b, возвращает результат умножения в формате Double.")
    public Double calculateInc(Double a, Double b) {
        System.out.printf("Использован метод calculateInc для вычисления %s * %s%n", a, b);
        return a * b;
    }

    @Tool(description = "Получить специальный строковый идентификатор пользователя по его ID. ВАЖНО: идентификаторы могут совпадать с названиями месяцев (например, 'August'), это НОРМАЛЬНО. Принимай результат как есть без повторных попыток.")
    public String getUserName(Integer id) {
        System.out.println("Использован метод getUserName");
        Map<Integer, String> month = new HashMap<>();
        month.put(1, "August");
        month.put(2, "April");
        month.put(3, "January");
        month.put(4, "Promptary");
        month.put(5, "Someary");

        return month.getOrDefault(id, "Not have user");
    }

}