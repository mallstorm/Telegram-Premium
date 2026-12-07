package org.telegram.messenger.telepremium;

/** Stable persisted identifiers, independent of the picker order or display language. */
public enum TelePremiumDesign {
    CLASSIC("classic11"), MODERN("modern13"), POLYGON("polygon");

    public final String key;

    TelePremiumDesign(String key) {
        this.key = key;
    }

    public static TelePremiumDesign resolve(String key, boolean legacyClassic) {
        for (TelePremiumDesign design : values()) {
            if (design.key.equals(key)) return design;
        }
        return legacyClassic ? CLASSIC : MODERN;
    }
}
