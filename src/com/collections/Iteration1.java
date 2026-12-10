package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class Iteration1 {

	public static void main(String[] args) {
		Collection<String> c = new ArrayList<>();
		c.add("Sathvika");
		c.add("Uma");
		c.add("Chaithu");
		c.add("samatha");
		c.add("Bhagya");
		Iterator<String> itr= c.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
			String c1 = itr.next();
//			if(c1.equals("Bhagya")) {
//				itr.remove();
//			}
		}
		System.out.println(c);
	}

}
