package javaPrograms;

public class EH5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			int i=10/0; //Arithmetic Exception
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		//Finally will always execute after try or catch block
		finally {
			System.out.println("Finally will always execute");
		}
		

	}

}
