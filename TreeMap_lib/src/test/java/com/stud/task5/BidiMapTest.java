package com.stud.task5;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BidiMapTest {

    private BidiMap<String, Integer> bidiMap;

    @BeforeEach
    void setUp() {
        bidiMap = new BidiMap<>();
    }

    @Test
    void testPutAndGet() {
        bidiMap.put("One", 1);
        bidiMap.put("Two", 2);

        assertEquals(1, bidiMap.get("One"));
        assertEquals(2, bidiMap.get("Two"));

        assertEquals("One", bidiMap.getKey(1));
        assertEquals("Two", bidiMap.getKey(2));
    }

    @Test
    void testUniqueConstraint() {
        bidiMap.put("One", 1);
        bidiMap.put("Two", 1); //удалит "One"

        assertNull(bidiMap.get("One"));
        assertEquals(1, bidiMap.get("Two"));
        assertEquals("Two", bidiMap.getKey(1));
        assertEquals(1, bidiMap.size());
    }

    @Test
    void testRemove() {
        bidiMap.put("One", 1);
        bidiMap.put("Two", 2);

        assertEquals(1, bidiMap.remove("One"));
        assertNull(bidiMap.get("One"));
        assertNull(bidiMap.getKey(1));
        assertEquals(1, bidiMap.size());
    }

    @Test
    void testRemoveValue() {
        bidiMap.put("One", 1);
        bidiMap.put("Two", 2);

        assertEquals("Two", bidiMap.removeValue(2));
        assertNull(bidiMap.get("Two"));
        assertNull(bidiMap.getKey(2));
        assertEquals(1, bidiMap.size());
    }

    @Test
    void testContains() {
        bidiMap.put("One", 1);
        bidiMap.put("Two", 2);

        assertTrue(bidiMap.containsKey("One"));
        assertTrue(bidiMap.containsKey("Two"));
        assertTrue(bidiMap.containsValue(1));
        assertTrue(bidiMap.containsValue(2));

        assertFalse(bidiMap.containsKey("Three"));
        assertFalse(bidiMap.containsValue(3));
    }

    @Test
    void testInverse() {
        bidiMap.put("One", 1);
        bidiMap.put("Two", 2);

        BidiMap<Integer, String> inverse = bidiMap.inverse();

        assertEquals("One", inverse.get(1));
        assertEquals("Two", inverse.get(2));
        assertEquals(1, inverse.getKey("One"));
        assertEquals(2, inverse.getKey("Two"));
    }

    @Test
    void testClear() {
        bidiMap.put("One", 1);
        bidiMap.put("Two", 2);

        bidiMap.clear();

        assertTrue(bidiMap.isEmpty());
        assertEquals(0, bidiMap.size());
        assertFalse(bidiMap.containsKey("One"));
        assertFalse(bidiMap.containsValue(1));
    }

    @Test
    void testEntrySets() {
        bidiMap.put("One", 1);
        bidiMap.put("Two", 2);

        assertEquals(2, bidiMap.entrySet().size());
        assertEquals(2, bidiMap.reverseEntrySet().size());
    }
}