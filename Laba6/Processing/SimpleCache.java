package Laba6.Processing;

import Laba6.Annotations.Cache;

import java.util.HashMap;
import java.util.Map;

/** Простая модель кеша для демонстрации и тестирования @Cache. */
public class SimpleCache {
    private final Map<String, Map<String, Object>> storage = new HashMap<>();

    /** Создаёт пустой кеш. */
    public SimpleCache() {
    }

    /** Сохраняет значение во всех областях, указанных у класса объекта.
     * @param target объект, класс которого содержит @Cache
     * @param key ключ сохраняемого значения
     * @param value сохраняемое значение
     * @return true, если значение сохранено хотя бы в одной области
     * @throws IllegalArgumentException если объект null, ключ пустой или @Cache отсутствует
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

    /** Возвращает значение по имени области и ключу.
     * @param area имя области кеша
     * @param key ключ значения
     * @return сохранённое значение или null, если оно не найдено
     */
    public Object get(String area, String key) {
        Map<String, Object> values = storage.get(area);
        return values == null ? null : values.get(key);
    }

    /** Возвращает количество областей, в которых есть данные.
     * @return число непустых областей
     */
    public int getAreaCount() {
        return storage.size();
    }
}
