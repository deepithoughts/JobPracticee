package javaPrograms;

public class SearchElementinArray {

	public static void main(String[] args) {
		//Searching an element in an Array
		
		int a[]= {10,20,30,40,50,30};
		int search_no =30;
		
		//Introduce one logic here for this scenario
		//See Java Array - part2 video
		boolean status = false;
		
		for(int i=0;i<=a.length-1;i++)
		{
			if(a[i]==search_no)
			{
				System.out.println("Element is matched");
				status =true;
				break;
			}
			//Dont give else block bcos it need to search all the numbers for matching
			//Then only it should say element not found.But here if the element is found it 
			//immediately stops the search and exit. So its wrong to give the else block here
		}
		
		if(status==false)
		{
			System.out.println("Elements not matched");
		}
		//Instead of else block after for loop give this statement
		//Program is to find the number is present or not. Depends on the concept write program
		//This also wrond bcos it need to search all the elements then onky it shud say element not found
		//System.out.println("Element is not matched");
	}

}
