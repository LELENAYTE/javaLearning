package org.example.domain.enums;

public enum Denomination {
    THOUSAND(1000),
    FIVE_HUNDRED(500),
    HUNDRED(100),
    FIFTY(50),
    TEN(10),
    ONE(1);

    private final int value;

    Denomination(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static boolean canHandle(long amount) {
        if (amount <= 0) {
            return false;
        }

        int minNote = Integer.MAX_VALUE;
        for (Denomination d : Denomination.values()) {
            if (d.getValue() < minNote) {
                minNote = d.getValue();
            }
        }

        return amount % minNote == 0;
    }
}
