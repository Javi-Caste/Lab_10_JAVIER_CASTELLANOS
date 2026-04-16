package org.example;

public class Main {
	public static void main(String[] args) {
		Trie trie = new Trie();

		for (int i = 0; i < 5; i++) {
			trie.insert("carro");
		}
		for (int i = 0; i < 3; i++) {
			trie.insert("carbon");
		}
		for (int i = 0; i < 6; i++) {
			trie.insert("carton");
		}
		for (int i = 0; i < 4; i++) {
			trie.insert("carcaza");
		}
		for (int i = 0; i < 7; i++) {
			trie.insert("perro");
		}
		System.out.println("autocomplete(car): " + trie.autocomplete("car"));
		System.out.println("search(carro): " + trie.search("carro"));
		System.out.println("search(carros): " + trie.search("carros"));
		System.out.println("startsWith(car): " + trie.startsWith("car"));
		System.out.println("topWords(car, 2): " + trie.topWords("car", 2));
        // trie.preorder();
        // trie.postorder();
        // trie.bfs(); 
	}
}
