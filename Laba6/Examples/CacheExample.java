package Laba6.Examples;

import Laba6.Annotations.Cache;

/**
 * Демонстрирует использование аннотации @Cache с несколькими областями.
 * Класс содержит три области кеширования: users, orders и products.
 */
@Cache({"users", "orders", "products"})
public class CacheExample {
}