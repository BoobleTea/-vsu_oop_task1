package com.stud.task5;

import java.util.*;

public class BidiMap<K, V> implements Map<K, V> {

    private final Map<K, V> forwardMap;
    private final Map<V, K> reverseMap;

    public BidiMap() {
        this.forwardMap = new HashMap<>();
        this.reverseMap = new HashMap<>();
    }

    public BidiMap(int initialCapacity) {
        this.forwardMap = new HashMap<>(initialCapacity);
        this.reverseMap = new HashMap<>(initialCapacity);
    }

    @Override
    public int size() {
        return forwardMap.size();
    }

    @Override
    public boolean isEmpty() {
        return forwardMap.isEmpty();
    }

    @Override
    public boolean containsKey(Object key) {
        return forwardMap.containsKey(key);
    }

    @Override
    public boolean containsValue(Object value) {
        return reverseMap.containsKey(value);
    }

    @Override
    public V get(Object key) {
        return forwardMap.get(key);
    }

    public K getKey(V value) {
        return reverseMap.get(value);
    }

    @Override
    public V put(K key, V value) {
        if (forwardMap.containsKey(key)) {
            V oldValue = forwardMap.get(key);
            reverseMap.remove(oldValue);
        }

        if (reverseMap.containsKey(value)) {
            K oldKey = reverseMap.get(value);
            forwardMap.remove(oldKey);
        }

        forwardMap.put(key, value);
        reverseMap.put(value, key);
        return null;
    }

    @Override
    public V remove(Object key) {
        V value = forwardMap.remove(key);
        if (value != null) {
            reverseMap.remove(value);
        }
        return value;
    }

    public K removeValue(V value) {
        K key = reverseMap.remove(value);
        if (key != null) {
            forwardMap.remove(key);
        }
        return key;
    }

    @Override
    public void putAll(Map<? extends K, ? extends V> m) {
        for (Entry<? extends K, ? extends V> entry : m.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override
    public void clear() {
        forwardMap.clear();
        reverseMap.clear();
    }

    @Override
    public Set<K> keySet() {
        return forwardMap.keySet();
    }

    @Override
    public Collection<V> values() {
        return forwardMap.values();
    }

    public Set<V> valueSet() {
        return reverseMap.keySet();
    }

    @Override
    public Set<Entry<K, V>> entrySet() {
        return forwardMap.entrySet();
    }

    public Set<Entry<V, K>> reverseEntrySet() {
        Set<Entry<V, K>> entries = new HashSet<>();
        for (Entry<V, K> entry : reverseMap.entrySet()) {
            entries.add(new AbstractMap.SimpleEntry<>(entry.getKey(), entry.getValue()));
        }
        return entries;
    }

    public BidiMap<V, K> inverse() {
        BidiMap<V, K> inverse = new BidiMap<>();
        for (Entry<K, V> entry : forwardMap.entrySet()) {
            inverse.put(entry.getValue(), entry.getKey());
        }
        return inverse;
    }
}