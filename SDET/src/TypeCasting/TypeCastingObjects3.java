package TypeCasting;

//A b = (C) d;
//we use Pre defined classes and bjects for example

public class TypeCastingObjects3 {

	public static void main(String[] args) {
		
		//Example 1:
		Object o = new String("Welcome");
		StringBuffer sb= (StringBuffer)o; //Rule1 - yes Rule 2 - yes, Rule3 -
		
		//Example 2:
		//String s = new String("Welcome");
		//StringBuffer sb1 = (StringBuffer)s; //rule 1 - fail, so  no need to check other rules
		
		//Example 3 :
		Object o2 = new String("Welcome");
		StringBuffer sbb= (StringBuffer)o2; //Rule1 - valid , Rule2 - pass, Rule 3 -fail
		
		//Example 4:
		Object o3 = new String ("Welcome");
	//	StringBuffer sv = (String) o3; //Rule - yes , Rule 2 - fail,so no need to check rule 3
		
		//Example 5 : 
		String s = new String("Welcome");
		//StringBuffer ss= (String)s; //Rule1 - yes , Rule 2 - fail
		
		//Example 6:
		Object oi = new String("Welcome");
		String sa = (String)oi; //Rule 1 - yes, Rule 2 - yes , Rule 3 - yes
		//This is the right statement the typecasting statement is perfectly correct
		
		
	}

}
