package cacheexample;

import java.util.*;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class GenericCache<K, V> {
    private final int capacity;
    private final Map<K, V> cache;
    private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();

    // Constructor with custom capacity
    public GenericCache(int capacity) {
        this.capacity = capacity;
        this.cache = new LinkedHashMap<K, V>(capacity, 0.75f, true) {
            protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
                return size() > GenericCache.this.capacity;
            }
        };
    }

    // Put a key-value pair into the cache
    public void put(K key, V value) {
        lock.writeLock().lock();
        try {
            cache.put(key, value);
            System.out.println(Thread.currentThread().getName() + " -> Inserted: " + key + " = " + value);
        } finally {
            lock.writeLock().unlock();
        }
    }

    // Get value by key
    public V get(K key) {
        lock.readLock().lock();
        try {
            V value = cache.get(key);
            System.out.println(Thread.currentThread().getName() + " -> Retrieved: " + key + " = " + value);
            return value;
        } finally {
            lock.readLock().unlock();
        }
    }

    // Remove entry by key
    public void remove(K key) {
        lock.writeLock().lock();
        try {
            V removed = cache.remove(key);
            System.out.println(Thread.currentThread().getName() + " -> Removed: " + key + " = " + removed);
        } finally {
            lock.writeLock().unlock();
        }
    }

    // Check if a key exists
    public boolean containsKey(K key) {
        lock.readLock().lock();
        try {
            return cache.containsKey(key);
        } finally {
            lock.readLock().unlock();
        }
    }

    // Get current cache size
    public int size() {
        lock.readLock().lock();
        try {
            return cache.size();
        } finally {
            lock.readLock().unlock();
        }
    }

    // Check if cache is empty
    public boolean isEmpty() {
        return size() == 0;
    }

    // Clear all entries
    public void clear() {
        lock.writeLock().lock();
        try {
            cache.clear();
            System.out.println(Thread.currentThread().getName() + " -> Cache Cleared!");
        } finally {
            lock.writeLock().unlock();
        }
    }

    // Display cache contents
    @Override
    public String toString() {
        lock.readLock().lock();
        try {
            return "Cache Contents: " + cache.toString();
        } finally {
            lock.readLock().unlock();
        }
    }
}
