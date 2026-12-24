package Laba6.Test;

import Laba6.Annotations.Cache;
import Laba6.Examples.EmptyCacheExample;
import Laba6.Examples.CacheExample;
import Laba6.Processing.AnnotationProcessor;
import Laba6.Processing.SimpleCache;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Проверяет чтение @Cache и поведение модели кеша. */
public class CacheAnnotationTest {
    private AnnotationProcessor processor;
    private SimpleCache cache;

    /** Подготавливает обработчик и пустой кеш перед каждым тестом. */
    @BeforeEach
    void setUp() {
        processor = new AnnotationProcessor();
        cache = new SimpleCache();
    }

    /** Проверяет, что из аннотации считываются все имена областей. */
    @Test
    void shouldReadSeveralCacheAreas() {
        List<String> areas = processor.getCacheAreas(CacheExample.class);
        assertEquals(List.of("users", "orders", "products"), areas);
    }

    /** Проверяет сохранение значения во всех областях из @Cache. */
    @Test
    void shouldStoreValueInEveryNamedArea() {
        boolean stored = cache.putForAnnotatedAreas(
                new CacheExample(), "item-1", "значение"
        );

        assertTrue(stored);
        assertEquals("значение", cache.get("users", "item-1"));
        assertEquals("значение", cache.get("orders", "item-1"));
        assertEquals("значение", cache.get("products", "item-1"));
        assertEquals(3, cache.getAreaCount());
    }

    /** Проверяет сохранение значения в двух отдельно заданных областях. */
    @Test
    void shouldStoreValueInTwoNamedAreas() {
        boolean stored = cache.putForAnnotatedAreas(
                new TwoAreaTarget(), "item-3", "данные"
        );

        assertTrue(stored);
        assertEquals("данные", cache.get("first", "item-3"));
        assertEquals("данные", cache.get("second", "item-3"));
        assertEquals(2, cache.getAreaCount());
    }

    /** Проверяет, что пустой массив областей отключает кеширование. */
    @Test
    void shouldNotCacheWhenAreaListIsEmpty() {
        assertEquals(List.of(), processor.getCacheAreas(EmptyCacheExample.class));

        boolean stored = cache.putForAnnotatedAreas(
                new EmptyCacheExample(), "item-2", "значение"
        );

        assertFalse(stored);
        assertEquals(0, cache.getAreaCount());
        assertNull(cache.get("users", "item-2"));
    }

    /** Класс с несколькими именованными областями для проверки аннотации. */
    @Cache({"first", "second"})
    static class TwoAreaTarget {
    }
}
