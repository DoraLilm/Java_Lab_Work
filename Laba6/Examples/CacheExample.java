package Laba6.Examples;

import Laba6.Annotations.Cache;

/** Демонстрирует класс с несколькими областями кеширования. */
@Cache({"users", "orders", "products"})
public class CacheExample {
}
