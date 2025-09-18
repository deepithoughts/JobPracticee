package javaPrograms;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Creating ArryaList
		
		ArrayList<Object> obj = new ArrayList<Object>();
		obj.add(1);
		obj.add(3>12);
		obj.add('a');
		obj.add(4);
		obj.add("Selenium");
		
		//Print ArrayList Elements in 1st way
		System.out.println(obj);
		
		//Print Arryalist Element 2nd way -- (use for each loop)
		for(Object b : obj)
		{
			System.out.println("For Each Loop : " + b);
		}
		
		//Print ArrayList in 3rd way using (While Loop)
		Iterator abc =obj.iterator();
		while(abc.hasNext())
		{
			System.out.println("While Loop : " + abc.next());
		}
		
	}

}
