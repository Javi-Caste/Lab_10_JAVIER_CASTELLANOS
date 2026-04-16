package org.example;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Trie {
    private static class WordEntry {
        private final String word;
        private final int frequency;
        private final LocalDateTime createdAt;

        private WordEntry(String word, int frequency, LocalDateTime createdAt) {
            this.word = word;
            this.frequency = frequency;
            this.createdAt = createdAt;
        }
    }

    public static class Node {
        char letra;
        public int frecuencia = 0;
        public boolean isEndOfWord;
        LocalDateTime fechaCreacion;
        Node[] hijos;

        Node() {
            hijos = new Node[26];
            isEndOfWord = false;
            fechaCreacion = LocalDateTime.now();

        }
    }

    private Node root;

    public Trie() {
        this.root = new Node();
    }

    // Implementacion de Trie
    // Insertar una palabra
    public void insert(String word) {
        Node current = root;
        for (char c : word.toLowerCase().toCharArray()) {
            if (current.hijos[c - 'a'] == null) {
                current.hijos[c - 'a'] = new Node();
                current.hijos[c - 'a'].letra = c;
            }
            current = current.hijos[c - 'a'];
            current.frecuencia++;

        }
        current.isEndOfWord = true;

    }

    // Buscar una palabra
    public boolean search(String word) {
        Node current = root;
        for (char c : word.toLowerCase().toCharArray()) {
            if (current.hijos[c - 'a'] == null) {
                return false;
            }
            current = current.hijos[c - 'a'];
        }
        return current.isEndOfWord;
    }

    // Buscar un prefijo
    public boolean startsWith(String prefix) {
        Node current = root;
        for (char c : prefix.toLowerCase().toCharArray()) {
            if (current.hijos[c - 'a'] == null) {
                return false;
            }
            current = current.hijos[c - 'a'];
 
        }
        return true;
    }

    // Recorridos
    // Preorder
    public void preorder() {
        preorder(this.root);
    }

    private void preorder(Node root) {
        if (root == null)
            return;
        System.out.println(root.letra);
        for (Node child : root.hijos) {
            preorder(child);
        }
    }

    // Postorder
    public void postorder() {
        postorder(this.root);
    }

    private void postorder(Node root) {
        if (root == null)
            return;
        for (int i = 0; i < 26; i++) {
            postorder(root.hijos[i]);
        }

        System.out.println(root.letra);
    }

    // Breadth First Search
    public void bfs() {
        bfs(this.root);
    }

    private void bfs(Node root) {
        if (root == null)
            return;
        List<Node> queue = new ArrayList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            Node current = queue.remove(0);
            System.out.println(current.letra);
            for (Node child : current.hijos) {
                if (child != null) {
                    queue.add(child);
                }
            }
        }
    }

    // Autocompletado
    public List<String> autocomplete(String prefix) {
        Node current = root;
        for (char c : prefix.toLowerCase().toCharArray()) {
            if (current.hijos[c - 'a'] == null) {
                return List.of();
            }
            current = current.hijos[c - 'a'];
        }
        List<String> results = new ArrayList<>();
        autocomplete(current, results, new StringBuilder(prefix));
        return results;

    }

    private void autocomplete(Node root, List<String> results, StringBuilder sb) {
        if (root.isEndOfWord) {
            results.add(sb.toString());
        }
        for (int i = 0; i < 26; i++) {
            Node child = root.hijos[i];
            if (child == null)
                continue;
            sb.append((char) (i + 'a'));
            autocomplete(child, results, sb);
            sb.setLength(sb.length() - 1);
        }
    }

    public List<String> topWords(String prefix, int k) {
        if (k <= 0) {
            return List.of();
        }
        Node current = startPrefix(prefix);
        if (current == null) {
            return List.of();
        }
        List<WordEntry> entries = new ArrayList<>();
        collectTopWords(current, new StringBuilder(prefix), entries);
        entries.sort(Comparator
                .comparingInt((WordEntry entry) -> entry.frequency).reversed()
                .thenComparing((WordEntry entry) -> entry.createdAt, Comparator.reverseOrder())
                .thenComparing(entry -> entry.word));

        List<String> results = new ArrayList<>();
        for (int i = 0; i < Math.min(k, entries.size()); i++) {
            results.add(entries.get(i).word);
        }
        return results;
    }

    private void collectTopWords(Node root, StringBuilder currentWord, List<WordEntry> entries) {
        if (root == null)
            return;
        if (root.isEndOfWord) {
            entries.add(new WordEntry(currentWord.toString(), root.frecuencia, root.fechaCreacion));
        }
        for (Node child : root.hijos) {
            if (child == null) {
                continue;
            }
            currentWord.append(child.letra);
            collectTopWords(child, currentWord, entries);
            currentWord.setLength(currentWord.length() - 1);
        }
   }

    private Node startPrefix(String prefix) {
        Node current = root;
        for (char c : prefix.toLowerCase().toCharArray()) {
            if (current.hijos[c - 'a'] == null) {
                return null;
            }
            current = current.hijos[c - 'a'];
        }
        return current;
    }

}