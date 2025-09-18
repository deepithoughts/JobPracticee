package wrapperdataconversionjavapackage;

public class DataConversion {

	public static void main(String[] args) {
		
		//Scenario 1:  String ---> int, double, boolean
		
		//This method is Un Boxing method
		//String--->Int
		String s="Welcome"; //Cannot convert string to number
		
		//Here convert the string to integer using wrapper class
		String s1="10";
		String s2="20";
		int sum = Integer.parseInt(s2)+Integer.parseInt(s1);
		System.out.println(sum);
		
		//Convert String to Double using wrapper class
		String d1="10.5";
		String d2="12.5";
		double sum1 = Double.parseDouble(d2)+Double.parseDouble(d1);
		System.out.println(sum1);
		
		//Convert String to boolean
		String b="true";
		boolean bval = Boolean.parseBoolean(b);
		System.out.println(b);
		
		//Convert String to char
		//**** Cannot convert String with multiple characters to single character Char is not possible
		
		//Scenario 2 : int,double,char,boolean ---> String	
		//This method is called AutoBoxing
		//Here only one method is available String.valueOf()
		int x=100;
		String q=String.valueOf(x);
		
		double f=22.6;
		String dd=String.valueOf(f);
		
		boolean bb=true;
		String bvalue=String.valueOf(bb);
		
		char p='H';
		String ch = String.valueOf(p); //Here char to String is possible
		
		
		
		
		
	}

}
