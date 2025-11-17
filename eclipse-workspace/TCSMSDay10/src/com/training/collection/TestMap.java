package com.training.collection;

import java.util.HashMap;

public class TestMap {

	public static void main(String[] args) {

		String str = "The rapid advancement of technology has transformed nearly every aspect of human life. From the way we communicate to how we work, learn, and entertain ourselves, digital innovations have become deeply embedded in our daily routines. Smartphones and the internet have made information accessible at our fingertips, enabling instant connectivity across the globe. Businesses now rely on automation and artificial intelligence to streamline operations and improve efficiency, while individuals benefit from smart devices that simplify household tasks. However, this progress also brings challenges such as cybersecurity threats, data privacy concerns, and the risk of overdependence on machines. As society moves forward, it is essential to strike a balance between embracing technological growth and maintaining ethical standards. Education and awareness play a crucial role in ensuring that technology serves humanity positively, fostering inclusivity and sustainability rather than creating divides. Ultimately, the future of technology lies in responsible innovation—where progress is guided by values that prioritize human well-being and global harmony.";

		String words[] = str.split(" ");

		HashMap<String, Integer> wordFreqHashMap = new HashMap<>();

		for (String w : words) {

			wordFreqHashMap.put(w, wordFreqHashMap.getOrDefault(w, 0) + 1);
		}

		for (String key : wordFreqHashMap.keySet()) {
			System.out.println(key + " : " + wordFreqHashMap.get(key));
		}
	}

}
