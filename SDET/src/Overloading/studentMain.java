package Overloading;

public class studentMain {

	public static void main(String[] args) {

		//creating object with reference variable
		//Student s = new Student();
		
		/*s.sid=1;
		s.sname="Deepika";
		s.printStudentData();*/
		
		//Using Method we are passing the method
		/*s.setStudentName(12, "Dhanvanth");
		s.printStudentData();
		
		//Creating an object without reference variable
		//In this way also we can access data
		
		//For the below code u will get 0 and null answers bcos there is not refernce varaible
	/*	new Student();
		
		new Student().sid=100;
		new Student().sname="Dhanvanth";
		
		new Student().printStudentData();*/
		
		//Constructor
		//Here Constructor will ask the variables to assign
		Student s = new Student(30,"Siva");
		s.printStudentData();

	}

}
