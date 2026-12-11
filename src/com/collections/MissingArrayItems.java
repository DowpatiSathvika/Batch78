package com.collections;

import java.util.ArrayList;

public class MissingArrayItems {

	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>();

		list.add(1);

		list.add(3);

		list.add(5);

		list.add(7);

		for (int i = list.get(0); i < list.get(list.size()-1); i++) {
			if (!list.contains(i)) {
                System.out.println(i);
            }
			
		}
	}

}
