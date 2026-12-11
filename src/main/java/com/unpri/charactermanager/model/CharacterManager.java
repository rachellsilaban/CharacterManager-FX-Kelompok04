package com.unpri.charactermanager.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class CharacterManager {

    private final List<Character> characters = new ArrayList<>();
    private int nextId = 1;

    // Menambahkan karakter baru
    public Character addCharacter(String name, CharacterType type, int level) {
        validateDuplicateName(name, null);

        Character character = new Character(nextId, name, type, level);

        characters.add(character);
        nextId++;

        return character;
    }

    // Mengubah data karakter berdasarkan ID
    public Character updateCharacter(int id, String name,
                                     CharacterType type, int level) {

        Character character = findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Karakter dengan ID tersebut tidak ditemukan."
                ));

        validateDuplicateName(name, id);
        character.update(name, type, level);

        return character;
    }

    // Menghapus karakter berdasarkan ID
    public boolean deleteCharacter(int id) {
        return characters.removeIf(character -> character.getId() == id);
    }

    // Mencari karakter berdasarkan ID
    public Optional<Character> findById(int id) {
        return characters.stream()
                .filter(character -> character.getId() == id)
                .findFirst();
    }

    // Mencari karakter berdasarkan nama
    public Optional<Character> findByName(String name) {
        if (name == null || name.isBlank()) {
            return Optional.empty();
        }

        return characters.stream()
                .filter(character ->
                        character.getName().equalsIgnoreCase(name.trim()))
                .findFirst();
    }

    // Mengambil karakter berdasarkan tipe tertentu
    public List<Character> getCharactersByType(CharacterType type) {
        if (type == null) {
            throw new IllegalArgumentException(
                    "Tipe karakter wajib dipilih."
            );
        }

        List<Character> filteredCharacters = characters.stream()
                .filter(character -> character.getType() == type)
                .toList();

        return Collections.unmodifiableList(filteredCharacters);
    }

    // Mengambil seluruh data karakter
    public List<Character> getAllCharacters() {
        return Collections.unmodifiableList(
                new ArrayList<>(characters)
        );
    }

    // Menghitung jumlah karakter
    public int getCharacterCount() {
        return characters.size();
    }

    // Menghitung rata-rata level karakter
    public double getAverageLevel() {
        return characters.stream()
                .mapToInt(Character::getLevel)
                .average()
                .orElse(0.0);
    }

    // Memeriksa apakah nama sudah digunakan
    public boolean isNameTaken(String name) {
        return findByName(name).isPresent();
    }

    // Memeriksa nama duplikat tanpa membedakan huruf besar dan kecil
    private void validateDuplicateName(String name, Integer excludedId) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Nama karakter tidak boleh kosong atau hanya spasi."
            );
        }

        boolean duplicate = characters.stream()
                .anyMatch(character ->
                        character.getName().equalsIgnoreCase(name.trim())
                                && (excludedId == null
                                || character.getId() != excludedId)
                );

        if (duplicate) {
            throw new IllegalArgumentException(
                    "Nama karakter sudah digunakan."
            );
        }
    }
}