package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class Iteration2 {

	public static void main(String[] args) {
		Collection<Integer> c = new ArrayList<>();
		c.add(10);
		c.add(25);
		c.add(30);
		c.add(45);
		c.add(50);
		int evenCount = 0;
		int OddCount = 0;
		Iterator<Integer> itr = c.iterator();
		while (itr.hasNext()) {
			Integer c1 = itr.next();
			if(c1%2==0) {
				evenCount++;
			}else {
				OddCount++;
			}
				
		}
		System.out.println(evenCount);
		System.out.println(OddCount);
	}

}
