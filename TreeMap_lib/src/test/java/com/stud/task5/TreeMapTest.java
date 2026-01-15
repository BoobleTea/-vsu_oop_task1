package com.stud.task5;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;

class TreeMapTest {

    private TreeMap<Integer, String> treeMap;

    @BeforeEach
    void setUp() {
        treeMap = new TreeMap<>();
    }

    @Test
    void testPutAndGet() {
        assertNull(treeMap.put(1, "One"));
        assertNull(treeMap.put(2, "Two"));
        assertNull(treeMap.put(3, "Three"));

        assertEquals("One", treeMap.get(1));
        assertEquals("Two", treeMap.get(2));
        assertEquals("Three", treeMap.get(3));
        assertEquals(3, treeMap.size());
    }

    @Test
    void testPutDuplicateKey() {
        treeMap.put(1, "One");
        assertEquals("One", treeMap.put(1, "Uno"));
        assertEquals("Uno", treeMap.get(1));
        assertEquals(1, treeMap.size());
    }

    @Test
    void testRemove() {
        treeMap.put(1, "One");
        treeMap.put(2, "Two");
        treeMap.put(3, "Three");

        assertEquals("Two", treeMap.remove(2));
        assertNull(treeMap.get(2));
        assertEquals(2, treeMap.size());
        assertTrue(treeMap.containsKey(1));
        assertTrue(treeMap.containsKey(3));
    }

    @Test
    void testContainsKey() {
        treeMap.put(1, "One");
        treeMap.put(2, "Two");

        assertTrue(treeMap.containsKey(1));
        assertTrue(treeMap.containsKey(2));
        assertFalse(treeMap.containsKey(3));
    }

    @Test
    void testContainsValue() {
        treeMap.put(1, "One");
        treeMap.put(2, "Two");

        assertTrue(treeMap.containsValue("One"));
        assertTrue(treeMap.containsValue("Two"));
        assertFalse(treeMap.containsValue("Three"));
    }

    @Test
    void testClear() {
        treeMap.put(1, "One");
        treeMap.put(2, "Two");

        treeMap.clear();

        assertTrue(treeMap.isEmpty());
        assertEquals(0, treeMap.size());
        assertFalse(treeMap.containsKey(1));
    }

    @Test
    void testKeySet() {
        treeMap.put(3, "Three");
        treeMap.put(1, "One");
        treeMap.put(2, "Two");

        var keys = treeMap.keySet();
        assertEquals(3, keys.size());
        assertTrue(keys.contains(1));
        assertTrue(keys.contains(2));
        assertTrue(keys.contains(3));
    }

    @Test
    void testValues() {
        treeMap.put(1, "One");
        treeMap.put(2, "Two");
        treeMap.put(3, "Three");

        var values = treeMap.values();
        assertEquals(3, values.size());
        assertTrue(values.contains("One"));
        assertTrue(values.contains("Two"));
        assertTrue(values.contains("Three"));
    }

    @Test
    void testEntrySet() {
        treeMap.put(1, "One");
        treeMap.put(2, "Two");

        var entries = treeMap.entrySet();
        assertEquals(2, entries.size());

        for (Map.Entry<Integer, String> entry : entries) {
            if (entry.getKey() == 1) {
                assertEquals("One", entry.getValue());
            } else if (entry.getKey() == 2) {
                assertEquals("Two", entry.getValue());
            }
        }
    }

    @Test
    void testFirstAndLast() {
        treeMap.put(5, "Five");
        treeMap.put(2, "Two");
        treeMap.put(8, "Eight");
        treeMap.put(1, "One");
        treeMap.put(9, "Nine");

        assertEquals(1, treeMap.firstKey());
        assertEquals(9, treeMap.lastKey());

        var firstEntry = treeMap.firstEntry();
        assertEquals(1, firstEntry.getKey());
        assertEquals("One", firstEntry.getValue());

        var lastEntry = treeMap.lastEntry();
        assertEquals(9, lastEntry.getKey());
        assertEquals("Nine", lastEntry.getValue());
    }
}