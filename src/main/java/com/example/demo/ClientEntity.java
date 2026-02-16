package com.example.demo;


import com.fasterxml.jackson.annotation.JsonPropertyDescription;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

public record ClientEntity(
        @JsonPropertyDescription("Имя пользователя")
        @NotNull String name,

        @JsonPropertyDescription("Возраст пользователя")
        @Min(1) @Max(120) int age,

        @JsonPropertyDescription("Текущее место работы пользователя")
        String work
) {}