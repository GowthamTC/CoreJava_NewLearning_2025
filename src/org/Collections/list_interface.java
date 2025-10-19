package org.Collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class list_interface {

	public static void main(String[] args) {

		List li = new ArrayList();
		li.add(10);
		li.add("Gowtham");
		li.add(8555.855f);
		li.add('M');
		li.add(true);
		li.add(null);

		System.out.println(li);

		int size = li.size();
		System.out.println(size);

		Object object = li.get(3);
		System.out.println(object);

// Normal for loop		
		for (int i = 0; i < li.size(); i++) {

			Object object2 = li.get(i);
			System.out.println(object2);
		}
// Enhanced For loop
		System.out.println("Enhanced For loop");
		for (Object abc : li) {

			System.out.println(abc);

		}

	}

}
