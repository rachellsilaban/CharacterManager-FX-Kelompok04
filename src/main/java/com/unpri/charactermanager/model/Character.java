
package com.unpri.charactermanager.model;

public class Character {

    private final int id;
    private String name;
    private CharacterType type;
    private int level;

    public Character(int id, String name, CharacterType type, int level) {
        if (id < 1) {
            throw new IllegalArgumentException(
                "ID karakter harus lebih dari 0."
            );
        }

        validateName(name);
        validateType(type);
        validateLevel(type, level);

        this.id = id;
        this.name = name.trim();
        this.type = type;
        this.level = level;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public CharacterType getType() {
        return type;
    }

    public int getLevel() {
        return level;
    }

    public void update(String name, CharacterType type, int level) {
        validateName(name);
        validateType(type);
        validateLevel(type, level);

        this.name = name.trim();
        this.type = type;
        this.level = level;
    }

    private static void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                "Nama karakter tidak boleh kosong atau hanya spasi."
            );
        }
    }

    private static void validateType(CharacterType type) {
        if (type == null) {
            throw new IllegalArgumentException(
                "Tipe karakter wajib dipilih."
            );
        }
    }

    private static void validateLevel(CharacterType type, int level) {
        if (level < 1 || level > 99) {
            throw new IllegalArgumentException(
                "Level karakter harus berada antara 1 sampai 99."
            );
        }

        if (type == CharacterType.MAGE && level > 60) {
            throw new IllegalArgumentException(
                "Level maksimal untuk karakter Mage adalah 60."
            );
        }
    }
}
