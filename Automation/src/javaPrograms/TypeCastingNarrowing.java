package javaPrograms;

public class TypeCastingNarrowing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Double to int Conversion
		double b =5.9;
		int a = (int)b;
		System.out.println(b);
		System.out.println(a);
		
		//String to int conversion
		String s="10";
		int i =Integer.parseInt(s);
		System.out.println(i);   //10

		//Into to String Conversion
		int z=5;
		String t = String.valueOf(z);
		System.out.println(t.length()); //1
		System.out.println(t); //5
		
		
		
		
	}

}
