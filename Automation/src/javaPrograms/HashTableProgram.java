package javaPrograms;


import java.util.Hashtable;

public class HashTableProgram {

	public static void main(String[] args) {
		
		Hashtable<Integer,String> hm = new Hashtable<Integer,String>();
		//It always works on key and value pairs
		hm.put(1, "Jan");
		hm.put(2, "Feb");
		hm.put(3, "Mar");
		
		System.out.println(hm.get(1));
		System.out.println(hm.get(2));
		System.out.println(hm.get(3));

		//To get all values with key and pairs
		//The answer displayed in reverse format
		System.out.println(hm); 
		
	}

}
