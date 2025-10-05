package item42;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Sorter {
	public void sort1(List<String> words) {
		// Anonymous class instance as a function object - obsolete!
		Collections.sort(words, new Comparator<String>() {
			public int compare(String s1, String s2) {
				return Integer.compare(s2.length(), s2.length());

			}
		});
	}

	public void sort2(List<String> words) {
		// Lambda expression as function object (replaces anonymous class)
		Collections.sort(words,
				(s1, s2) -> Integer.compare(s1.length(), s2.length()));
	}

	public void sort3(List<String> words) {
		Collections.sort(words, Comparator.comparingInt(String::length));
	}

	public void sort4(List<String> words) {
		words.sort(Comparator.comparingInt(String::length));
	}
}
