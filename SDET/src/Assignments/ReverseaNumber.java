package Assignments;

public class ReverseaNumber {

	public static void main(String[] args) {
		
		//Reverse a Number
		int num =1234;
		/*int rev=0;
		
		while(num!=0)
		{
			rev=rev*10 + num%10;
			num=num/10;
		}
		System.out.println("Reverse number is :"+ rev);
		*/
		
		//Another method using StringBuffer class
		
		/*StringBuffer sb = new StringBuffer(String.valueOf(num)); //Convert int to string
		StringBuffer rev = sb.reverse();
		System.out.println("Reverse number iss :"+ rev);*/
		
		//3rd MEthod using StringBuilder class which has Reverse()
		StringBuilder sbl = new StringBuilder();
		sbl.append(num);
		StringBuilder rev = sbl.reverse();
		System.out.println("Reverse number iss1 :"+ rev);
		
		
		
		
	}

}
