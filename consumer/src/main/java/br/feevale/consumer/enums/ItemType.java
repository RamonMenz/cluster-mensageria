package br.feevale.consumer.enums;

import java.util.Random;

public enum ItemType {

    TYPE_A("Tipo_A", 3500),
    TYPE_B("Tipo_B", 5000);

    private static final Random RANDOM = new Random();
    private final String name;
    private final Integer productionTime;

    ItemType(String name, Integer productionTime) {
        this.name = name;
        this.productionTime = productionTime;
    }

    public String getName() {
        return name;
    }

    public Integer getConsumptionTime() {
        return productionTime * 2;
    }

    public static ItemType getRandomQueueType() {
        return RANDOM.nextBoolean() ? TYPE_A : TYPE_B;
    }

    public static ItemType fromName(String name) {
        for (ItemType item : values()) {
            if (item.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }
        throw new IllegalArgumentException("Tipo de item desconhecido: " + name);
    }

}
