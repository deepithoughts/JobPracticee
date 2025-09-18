package javaPrograms;

public class EH2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = null;
		
		//Right click the below line and select surround with -> Try catch/block it will write the try/catch block
		//We can have multiple try blocks also
		try {
			System.out.println(s.length());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		System.out.println("Exception Handled");
	}

}
