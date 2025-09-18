package demoProject;

import files.Payload;
import io.restassured.path.json.JsonPath;

public class ComplexJson {

	public static void main(String[] args) {

		//Example for nested jsons
		
		JsonPath js=new JsonPath(Payload.CoffeeData());
		int regionsize=js.getInt("coffee.region.size()");
		System.out.println(regionsize);
		
		//GEt Country id
		int id = js.getInt("coffee.country.id");
		System.out.println(id);
		
		//Get Company name from coffee
		String companyname = js.getString("coffee.country.company");
		System.out.println(companyname);
		
		//Get Person name from brewing company
		String personname = js.getString("brewing.region[1].name");
		System.out.println(personname);
		
		//Print all region name
		for(int i=0;i<regionsize;i++)
		{
			String regionname = js.getString("coffee.region["+i+"].name");
			System.out.println(regionname);
		}
		
		//Get id by name for coffee company
		for(int i=0;i<regionsize;i++)
		{
			String regionname = js.getString("coffee.region["+i+"].name");
			if(regionname.equalsIgnoreCase("Don joeh"))
			{
			int id1 = js.getInt("coffee.region["+i+"].id");
			System.out.println(id1);
			break;
			}
		}
		
		
		
		
	}

}
