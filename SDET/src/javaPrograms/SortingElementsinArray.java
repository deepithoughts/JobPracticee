package javaPrograms;

import java.util.Arrays;

public class SortingElementsinArray {

	public static void main(String[] args) {
		
		//Sorting the number in an Array
		
		int a[]= {50,2,0,70,45};
		System.out.println("Before sorting" + Arrays.toString(a));
		Arrays.sort(a); //used for sorting numbers
		System.out.println("After sorting" + Arrays.toString(a));

		//Sorting Strings
		String[] s = {"g","h","a","d"};
		System.out.println("Before sorting" + Arrays.toString(s));
		Arrays.sort(s); //used for sorting numbers
		System.out.println("After sorting" + Arrays.toString(s));
		
	}

}
