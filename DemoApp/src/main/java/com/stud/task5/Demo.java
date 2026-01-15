package com.stud.task5;

import java.util.*;

public class Demo {
    static Scanner sc = new Scanner(System.in);

    private static String getString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().strip();
    }

    private static int getInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().strip();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }

    public static void treeMapDemo() {
        TreeMap<Integer, String> treeMap = new TreeMap<>();
        System.out.println("--- TreeMap Demo (Red-Black Tree) ---");

        while (true) {
            System.out.println("\nCurrent TreeMap size: " + treeMap.size());
            System.out.println("Tree structure:");
            treeMap.printTree();

            System.out.println("\nChoose TreeMap method to demo:");
            System.out.println("\t1 - put(key, value)");
            System.out.println("\t2 - get(key)");
            System.out.println("\t3 - remove(key)");
            System.out.println("\t4 - containsKey(key)");
            System.out.println("\t5 - containsValue(value)");
            System.out.println("\t6 - firstKey() / lastKey()");
            System.out.println("\t7 - firstEntry() / lastEntry()");
            System.out.println("\t8 - keySet()");
            System.out.println("\t9 - values()");
            System.out.println("\t10 - entrySet()");
            System.out.println("\t11 - clear()");
            System.out.println("\tb - Back to main menu");

            String choice = getString("Input value: ");
            switch (choice) {
                case "1":
                    int key = getInt("Enter key (integer): ");
                    String value = getString("Enter value: ");
                    treeMap.put(key, value);
                    System.out.println("Added: " + key + " -> " + value);
                    break;
                case "2":
                    key = getInt("Enter key to get: ");
                    String result = treeMap.get(key);
                    System.out.println("Value: " + (result != null ? result : "null"));
                    break;
                case "3":
                    key = getInt("Enter key to remove: ");
                    String removed = treeMap.remove(key);
                    System.out.println("Removed: " + (removed != null ? removed : "null"));
                    break;
                case "4":
                    key = getInt("Enter key to check: ");
                    boolean contains = treeMap.containsKey(key);
                    System.out.println("Contains key: " + contains);
                    break;
                case "5":
                    value = getString("Enter value to check: ");
                    contains = treeMap.containsValue(value);
                    System.out.println("Contains value: " + contains);
                    break;
                case "6":
                    Integer first = treeMap.firstKey();
                    Integer last = treeMap.lastKey();
                    System.out.println("First key: " + (first != null ? first : "null"));
                    System.out.println("Last key: " + (last != null ? last : "null"));
                    break;
                case "7":
                    Map.Entry<Integer, String> firstEntry = treeMap.firstEntry();
                    Map.Entry<Integer, String> lastEntry = treeMap.lastEntry();
                    System.out.println("First entry: " + (firstEntry != null ? firstEntry : "null"));
                    System.out.println("Last entry: " + (lastEntry != null ? lastEntry : "null"));
                    break;
                case "8":
                    System.out.println("Keys: " + treeMap.keySet());
                    break;
                case "9":
                    System.out.println("Values: " + treeMap.values());
                    break;
                case "10":
                    System.out.println("Entries: " + treeMap.entrySet());
                    break;
                case "11":
                    treeMap.clear();
                    System.out.println("TreeMap cleared.");
                    break;
                case "b":
                    System.out.println("Returning to main menu");
                    return;
                default:
                    System.out.println("Please input a correct value.");
            }
        }
    }

    public static void bidiMapDemo() {
        BidiMap<String, Integer> bidiMap = new BidiMap<>();
        System.out.println("--- BidiMap Demo (Bi-directional Map) ---");

        while (true) {
            System.out.println("\nCurrent BidiMap:");
            System.out.println("Forward: " + bidiMap);
            System.out.println("Reverse view: " + bidiMap.reverseEntrySet());

            System.out.println("\nChoose BidiMap method to demo:");
            System.out.println("\t1 - put(key, value)");
            System.out.println("\t2 - get(key)");
            System.out.println("\t3 - getKey(value)");
            System.out.println("\t4 - remove(key)");
            System.out.println("\t5 - removeValue(value)");
            System.out.println("\t6 - containsKey(key)");
            System.out.println("\t7 - containsValue(value)");
            System.out.println("\t8 - keySet()");
            System.out.println("\t9 - valueSet()");
            System.out.println("\t10 - entrySet()");
            System.out.println("\t11 - inverse()");
            System.out.println("\t12 - clear()");
            System.out.println("\tb - Back to main menu");

            String choice = getString("Input value: ");
            switch (choice) {
                case "1":
                    String key = getString("Enter key (string): ");
                    int value = getInt("Enter value (integer): ");
                    bidiMap.put(key, value);
                    System.out.println("Added: " + key + " <-> " + value);
                    break;
                case "2":
                    key = getString("Enter key to get value: ");
                    Integer result = bidiMap.get(key);
                    System.out.println("Value: " + (result != null ? result : "null"));
                    break;
                case "3":
                    value = getInt("Enter value to get key: ");
                    String keyResult = bidiMap.getKey(value);
                    System.out.println("Key: " + (keyResult != null ? keyResult : "null"));
                    break;
                case "4":
                    key = getString("Enter key to remove: ");
                    Integer removed = bidiMap.remove(key);
                    System.out.println("Removed value: " + (removed != null ? removed : "null"));
                    break;
                case "5":
                    value = getInt("Enter value to remove: ");
                    keyResult = bidiMap.removeValue(value);
                    System.out.println("Removed key: " + (keyResult != null ? keyResult : "null"));
                    break;
                case "6":
                    key = getString("Enter key to check: ");
                    boolean contains = bidiMap.containsKey(key);
                    System.out.println("Contains key: " + contains);
                    break;
                case "7":
                    value = getInt("Enter value to check: ");
                    contains = bidiMap.containsValue(value);
                    System.out.println("Contains value: " + contains);
                    break;
                case "8":
                    System.out.println("Keys: " + bidiMap.keySet());
                    break;
                case "9":
                    System.out.println("Values: " + bidiMap.valueSet());
                    break;
                case "10":
                    System.out.println("Entries: " + bidiMap.entrySet());
                    break;
                case "11":
                    BidiMap<Integer, String> inverse = bidiMap.inverse();
                    System.out.println("Inverse map: " + inverse);
                    break;
                case "12":
                    bidiMap.clear();
                    System.out.println("BidiMap cleared.");
                    break;
                case "b":
                    System.out.println("Returning to main menu");
                    return;
                default:
                    System.out.println("Please input a correct value.");
            }
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== TreeMap and BidiMap Demo ===");
            System.out.println("Choose structure to demo:");
            System.out.println("\t1 - TreeMap (Red-Black Tree implementation)");
            System.out.println("\t2 - BidiMap (Bi-directional Map)");
            System.out.println("\tq - exit");

            String choice = getString("Input value: ");
            switch (choice) {
                case "1":
                    treeMapDemo();
                    break;
                case "2":
                    bidiMapDemo();
                    break;
                case "q":
                    System.out.println("Exiting demo.");
                    System.exit(0);
                default:
                    System.out.println("Please input a correct value.");
            }
        }
    }
}