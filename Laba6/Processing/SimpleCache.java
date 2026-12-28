package Laba6.Processing;

import Laba6.Annotations.Cache;

import java.util.HashMap;
import java.util.Map;

/**
 * Реализует простое хранилище данных с разделением по областям кеширования.
 * Названия областей получаются из аннотации @Cache.
 * Для хранения данных используются вложенные отображения Map.
 */
public class SimpleCache {
    /**
     * Хранит данные кеша.
     * Внешняя Map содержит названия областей, внутренняя Map —
     * пары из ключа и сохранённого значения.
     */
    private final Map<String, Map<String, Object>> storage = new HashMap<>();

    /**
     * Создаёт пустое хранилище кеша.
     */
    public SimpleCache() {
    }

    /**
     * Сохраняет переданное значение во всех областях,
     * указанных в аннотации @Cache класса объекта.
     *
     * @param target объект, класс которого содержит аннотацию @Cache
     * @param key ключ, по которому будет сохранено значение
     * @param value значение, которое необходимо сохранить
     * @return true, если значение сохранено хотя бы в одной области;
     *         false, если список областей пуст
     * @throws IllegalArgumentException если объект равен null,
     *         ключ равен null или пустой, либо аннотация @Cache отсутствует
     */
    public boolean putForAnnotatedAreas(Object target, String key, Object value) {
        if (target == null || key == null || key.isBlank()) {
            throw new IllegalArgumentException("Объект и непустой ключ обязательны.");
        }
        Cache annotation = target.getClass().getAnnotation(Cache.class);
        if (annotation == null) {
            throw new IllegalArgumentException("У класса отсутствует @Cache.");
        }
        if (annotation.value().length == 0) {
            return false;
        }
        for (String area : annotation.value()) {
            storage.computeIfAbsent(area, ignored -> new HashMap<>()).put(key, value);
        }
        return true;
    }

    /**
     * Получает сохранённое значение из указанной области кеширования.
     *
     * @param area название области кеширования
     * @param key ключ, по которому необходимо найти значение
     * @return найденное значение или null, если область либо ключ отсутствуют
     */
    public Object get(String area, String key) {
        Map<String, Object> values = storage.get(area);
        return values == null ? null : values.get(key);
    }

    /**
     * Возвращает количество областей кеширования,
     * созданных в хранилище.
     *
     * @return количество областей кеширования
     */
    public int getAreaCount() {
        return storage.size();
    }
}
