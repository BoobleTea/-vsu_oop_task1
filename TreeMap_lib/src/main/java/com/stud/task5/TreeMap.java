package com.stud.task5;

import java.util.*;

public class TreeMap<K extends Comparable<K>, V> implements Map<K, V> {

    private TreeNode<K, V> root;
    private int size;
    private final Comparator<? super K> comparator;

    public TreeMap() {
        this.comparator = null;
    }

    public TreeMap(Comparator<? super K> comparator) {
        this.comparator = comparator;
    }

    private int compare(K k1, K k2) {
        if (comparator != null) {
            return comparator.compare(k1, k2);
        }
        return k1.compareTo(k2);
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean containsKey(Object key) {
        return getNode((K) key) != null;
    }

    @Override
    public boolean containsValue(Object value) {
        return findValue(root, value);
    }

    private boolean findValue(TreeNode<K, V> node, Object value) {
        if (node == null) return false;
        if (Objects.equals(node.value, value)) return true;
        return findValue(node.left, value) || findValue(node.right, value);
    }

    @Override
    public V get(Object key) {
        TreeNode<K, V> node = getNode((K) key);
        return node != null ? node.value : null;
    }

    private TreeNode<K, V> getNode(K key) {
        TreeNode<K, V> current = root;
        while (current != null) {
            int cmp = compare(key, current.key);
            if (cmp == 0) {
                return current;
            } else if (cmp < 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return null;
    }

    @Override
    public V put(K key, V value) {
        if (key == null) {
            throw new NullPointerException("Key cannot be null");
        }

        TreeNode<K, V> newNode = new TreeNode<>(key, value);

        if (root == null) {
            root = newNode;
            root.isRed = false; // Корень черный
            size = 1;
            return null;
        }

        TreeNode<K, V> parent = null;
        TreeNode<K, V> current = root;

        while (current != null) {
            parent = current;
            int cmp = compare(key, current.key);

            if (cmp == 0) {
                V oldValue = current.value;
                current.value = value;
                return oldValue;
            } else if (cmp < 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        newNode.parent = parent;
        int cmp = compare(key, parent.key);
        if (cmp < 0) {
            parent.left = newNode;
        } else {
            parent.right = newNode;
        }

        fixInsertion(newNode);
        size++;
        return null;
    }

    private void fixInsertion(TreeNode<K, V> node) {
        TreeNode<K, V> parent = node.parent;

        // Случай 1: node - корень
        if (parent == null) {
            node.isRed = false;
            return;
        }

        // Случай 2: родитель черный
        if (!parent.isRed) {
            return;
        }

        TreeNode<K, V> grandparent = parent.parent;
        if (grandparent == null) {
            parent.isRed = false;
            return;
        }

        TreeNode<K, V> uncle = getUncle(parent);

        // Случай 3: дядя красный
        if (uncle != null && uncle.isRed) {
            parent.isRed = false;
            uncle.isRed = false;
            grandparent.isRed = true;
            fixInsertion(grandparent);
            return;
        }

        // Случай 4 и 5: дядя черный или отсутствует
        if (parent == grandparent.left) {
            if (node == parent.right) {
                // Случай 4: левый-правый
                rotateLeft(parent);
                parent = node;
            }
            // Случай 5: левый-левый
            rotateRight(grandparent);
            parent.isRed = false;
            grandparent.isRed = true;
        } else {
            if (node == parent.left) {
                // Случай 4: правый-левый
                rotateRight(parent);
                parent = node;
            }
            // Случай 5: правый-правый
            rotateLeft(grandparent);
            parent.isRed = false;
            grandparent.isRed = true;
        }
    }

    private TreeNode<K, V> getUncle(TreeNode<K, V> parent) {
        TreeNode<K, V> grandparent = parent.parent;
        if (grandparent == null) return null;
        return parent == grandparent.left ? grandparent.right : grandparent.left;
    }

    private void rotateLeft(TreeNode<K, V> node) {
        TreeNode<K, V> rightChild = node.right;
        node.right = rightChild.left;

        if (rightChild.left != null) {
            rightChild.left.parent = node;
        }

        rightChild.parent = node.parent;

        if (node.parent == null) {
            root = rightChild;
        } else if (node == node.parent.left) {
            node.parent.left = rightChild;
        } else {
            node.parent.right = rightChild;
        }

        rightChild.left = node;
        node.parent = rightChild;
    }

    private void rotateRight(TreeNode<K, V> node) {
        TreeNode<K, V> leftChild = node.left;
        node.left = leftChild.right;

        if (leftChild.right != null) {
            leftChild.right.parent = node;
        }

        leftChild.parent = node.parent;

        if (node.parent == null) {
            root = leftChild;
        } else if (node == node.parent.right) {
            node.parent.right = leftChild;
        } else {
            node.parent.left = leftChild;
        }

        leftChild.right = node;
        node.parent = leftChild;
    }

    @Override
    public V remove(Object key) {
        TreeNode<K, V> node = getNode((K) key);
        if (node == null) {
            return null;
        }

        V oldValue = node.value;
        deleteNode(node);
        size--;
        return oldValue;
    }

    private void deleteNode(TreeNode<K, V> node) {
        if (node.left != null && node.right != null) {
            TreeNode<K, V> successor = findSuccessor(node);
            node.key = successor.key;
            node.value = successor.value;
            node = successor;
        }

        TreeNode<K, V> replacement = (node.left != null) ? node.left : node.right;

        if (replacement != null) {
            replacement.parent = node.parent;
            if (node.parent == null) {
                root = replacement;
            } else if (node == node.parent.left) {
                node.parent.left = replacement;
            } else {
                node.parent.right = replacement;
            }

            if (!node.isRed) {
                fixDeletion(replacement);
            }
        } else if (node.parent == null) {
            root = null;
        } else {
            if (!node.isRed) {
                fixDeletion(node);
            }

            if (node.parent != null) {
                if (node == node.parent.left) {
                    node.parent.left = null;
                } else {
                    node.parent.right = null;
                }
            }
        }
    }

    private TreeNode<K, V> findSuccessor(TreeNode<K, V> node) {
        if (node.right != null) {
            TreeNode<K, V> current = node.right;
            while (current.left != null) {
                current = current.left;
            }
            return current;
        }
        return null;
    }

    private void fixDeletion(TreeNode<K, V> node) {
        while (node != root && !node.isRed) {
            break;
        }
        node.isRed = false;
    }

    @Override
    public void putAll(Map<? extends K, ? extends V> m) {
        for (Entry<? extends K, ? extends V> entry : m.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override
    public void clear() {
        root = null;
        size = 0;
    }

    @Override
    public Set<K> keySet() {
        Set<K> keys = new LinkedHashSet<>();
        inOrderKeys(root, keys);
        return keys;
    }

    private void inOrderKeys(TreeNode<K, V> node, Set<K> keys) {
        if (node != null) {
            inOrderKeys(node.left, keys);
            keys.add(node.key);
            inOrderKeys(node.right, keys);
        }
    }

    @Override
    public Collection<V> values() {
        List<V> values = new ArrayList<>();
        inOrderValues(root, values);
        return values;
    }

    private void inOrderValues(TreeNode<K, V> node, List<V> values) {
        if (node != null) {
            inOrderValues(node.left, values);
            values.add(node.value);
            inOrderValues(node.right, values);
        }
    }

    @Override
    public Set<Entry<K, V>> entrySet() {
        Set<Entry<K, V>> entries = new LinkedHashSet<>();
        inOrderEntries(root, entries);
        return entries;
    }

    private void inOrderEntries(TreeNode<K, V> node, Set<Entry<K, V>> entries) {
        if (node != null) {
            inOrderEntries(node.left, entries);
            entries.add(new AbstractMap.SimpleEntry<>(node.key, node.value));
            inOrderEntries(node.right, entries);
        }
    }

    public void printTree() {
        printTree(root, "", true);
    }

    private void printTree(TreeNode<K, V> node, String prefix, boolean isTail) {
        if (node != null) {
            System.out.println(prefix + (isTail ? "'- " : "|- ") +
                    (node.isRed ? "R:" : "B:") + node.key + "=" + node.value);
            if (node.left != null || node.right != null) {
                if (node.left != null) {
                    printTree(node.left, prefix + (isTail ? "    " : "│   "), node.right == null);
                }
                if (node.right != null) {
                    printTree(node.right, prefix + (isTail ? "    " : "│   "), true);
                }
            }
        }
    }

    public K firstKey() {
        if (root == null) return null;
        TreeNode<K, V> current = root;
        while (current.left != null) {
            current = current.left;
        }
        return current.key;
    }

    public K lastKey() {
        if (root == null) return null;
        TreeNode<K, V> current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.key;
    }

    public Map.Entry<K, V> firstEntry() {
        if (root == null) return null;
        TreeNode<K, V> current = root;
        while (current.left != null) {
            current = current.left;
        }
        return new AbstractMap.SimpleEntry<>(current.key, current.value);
    }

    public Map.Entry<K, V> lastEntry() {
        if (root == null) return null;
        TreeNode<K, V> current = root;
        while (current.right != null) {
            current = current.right;
        }
        return new AbstractMap.SimpleEntry<>(current.key, current.value);
    }
}