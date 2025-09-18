package Collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetDemo {

	public static void main(String[] args) {
		
		//Declaration
		HashSet hs = new HashSet();
		//Set hs1 = new HashSet();
		//HashSet <String> hs2= new HashSet<String>();
		
		//Adding elements in Hashset
		hs.add(100);
		hs.add("Hi");
		hs.add(10.5);
		hs.add(null);
		hs.add(null);
		hs.add('A');
		hs.add(true);
		
		//Printing HashSet
		System.out.println(hs); //Duplicate will be removed, order will changed, multiple nulls removed
		
		//Size of the hashset
		System.out.println(hs.size());
		
		//Removing the element
		hs.remove(true); //Here no indexing so give the value
		System.out.println(hs); 
		
		//Inserting element - Set Collection
		//Hashing is not possible - if the values are stored in order we can insert, here everything stores
		//in randomn order so not possible
		
		//Accessing specific element - indexing is not there to retrieve
		//Accessing specific element is not possible - but indirect method we can access
		//Convert HashSet ---> ArrayList then access the particular element
		ArrayList a1 = new ArrayList(hs); //[null, Hi, A, 100, 10.5]
		System.out.println(a1.get(2));
		
		//Read all the elements using Enhanced for loop
		//Bcos indexing is not there so normal for loop is not used
		/*for(Object x:hs)
		{
			System.out.println(x);
		}*/
		
		//Another method to retrieve using Iterator
		Iterator it = hs.iterator();
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		
		//Clearing all elements in HashSet
		hs.clear();
		System.out.println(hs.isEmpty()); //true
		
		//Here we cannot remove all values.
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
