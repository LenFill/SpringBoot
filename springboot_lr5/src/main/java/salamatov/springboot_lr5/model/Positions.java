package salamatov.springboot_lr5.model;

import lombok.Getter;

@Getter
public enum Positions {
    DEV(2.2, false), // Разработчик
    HR(1.2, false),  // Специалист по персоналу
    TL(2.6, true),   // Руководитель команды
    QA(1.5, false),  // Тестировщик
    BA(1.8, false),  // Бизнес-аналитик
    PM(2.5, true);   // Руководитель проекта

    private final double positionCoefficient;
    private final boolean isManager;

    Positions(double positionCoefficient, boolean isManager) {
        this.positionCoefficient = positionCoefficient;
        this.isManager = isManager;
    }
}
