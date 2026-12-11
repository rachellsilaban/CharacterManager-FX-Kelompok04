
package com.unpri.charactermanager.model;

public enum CharacterType {

    WARRIOR("Warrior"),
    MAGE("Mage"),
    ARCHER("Archer"),
    HEALER("Healer");

    private final String displayName;

    CharacterType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
