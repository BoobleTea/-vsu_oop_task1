package com.stud.task5;

import java.util.Objects;

class TreeNode<K, V> {
    K key;
    V value;
    TreeNode<K, V> left;
    TreeNode<K, V> right;
    TreeNode<K, V> parent;
    boolean isRed;

    public TreeNode(K key, V value) {
        this.key = key;
        this.value = value;
        this.isRed = true; // Новые всегда красные
    }

    public TreeNode(K key, V value, boolean isRed) {
        this.key = key;
        this.value = value;
        this.isRed = isRed;
    }

    @Override
    public String toString() {
        return (isRed ? "R:" : "B:") + key + "=" + value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TreeNode<?, ?> treeNode = (TreeNode<?, ?>) o;
        return Objects.equals(key, treeNode.key);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(key);
    }
}