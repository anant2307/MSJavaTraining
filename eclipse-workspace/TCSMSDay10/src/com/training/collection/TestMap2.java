package com.training.collection;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import java.util.Map.Entry;

public class TestMap2 {

	public static void main(String[] args) {

		// Associated arrays or Dictionary

		HashMap<String, String> cc = new HashMap<>();

		cc.put("India", "New Delhi");
		cc.put("USA", "Washington DC");
		cc.put("Japan", "Tokyo");
		cc.put("China", "Bijing");

		System.out.println(cc.size());
		System.out.println(cc);

		String capital = cc.put("India", "New Delhi");
		System.out.println(capital);

		capital = cc.put("Germany", "Hmaburg");
		System.out.println(capital);

		System.out.println(cc.get("India"));

		cc.put(null, null);
		System.out.println(cc.size());
		cc.put(null, null);
		System.out.println(cc.size());
		System.out.println(cc);

		// Map view key ,value and key value

		Set<String> keys = cc.keySet();

		for (String key : keys) {
			System.out.println(key);
		}
		Collection<String> list = cc.values();
		System.out.println(list);

		Set<Entry<String, String>> kv = cc.entrySet();
		System.out.println(kv);

		Iterator<Entry<String, String>> it = kv.iterator();

		while (it.hasNext()) {

			Entry<String, String> entry = it.next();
			System.out.println(entry.getKey() + ": " + entry.getValue());
		}

	}
}
