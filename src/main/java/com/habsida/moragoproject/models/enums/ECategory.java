package com.habsida.moragoproject.models.enums;

public enum ECategory {
    WORK("Работа"),
    MEDICINE("Медицина"),
    AUTO("Авто"),
    SERVICES("Услуги"),
    BUSINESS("Бизнес"),
    GOVERNMENT("Государственные учреждения"),
    LAW("Закон"),
    EMERGENCY("Экстренный вызов");

    private String description;

    ECategory(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }


}
