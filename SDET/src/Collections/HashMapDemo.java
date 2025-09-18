package Collections;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public class HashMapDemo {

	public static void main(String[] args) {
		
		//Declaration
		//HashMap hm = new HashMap();
		//Map mp=new HashMap();
		HashMap<Integer,String> hm= new HashMap<Integer,String>();
		
		//Adding Pairs
		hm.put(101, "Jhon");
		hm.put(102, "Scott");
		hm.put(103, "Mary");
		hm.put(104, "Scott");
		hm.put(102, "David");
		
		System.out.println(hm); //{101=Jhon, 102=David, 103=Mary, 104=Scott}
		//Here the latest value is replaced for 102 id
		
		//Size of HashMap
		System.out.println(hm.size());
		
		//Remove pairs 
		System.out.println(hm.remove(103));
		System.out.println("After remvoing : "+ hm);
		
		//Access value of particular key
		System.out.println(hm.get(102));
		
		//Access all the keys from HashMap
		System.out.println(hm.keySet()); //get all keys [101, 102, 104]
		System.out.println(hm.values()); //get all values [Jhon, David, Scott]
		System.out.println(hm.entrySet()); //get all key and values [101=Jhon, 102=David, 104=Scott]
		
		//**set values comes in [...] and list values comes in  {....}
		
		//Reading data from HashMap - for loop not used no index
		
		//Enhanced for loop
		/*for(int k:hm.keySet())
		{
			System.out.println(k+"    "+hm.get(k	));
		}*/
		
		//Using Iterator here to retrieve all values from HAshMAp
		Iterator<Entry<Integer,String>> it = hm.entrySet().iterator(); //Entry set is used to retrieve Key , value pairs
		
		while(it.hasNext())
		{
			Entry<Integer,String> entry = it.next();
			System.out.println(entry.getKey() + "    " + entry.getValue());
		}
		
		//Clear the values
		hm.clear();
		System.out.println(hm.isEmpty()); //true
		
	}

}
