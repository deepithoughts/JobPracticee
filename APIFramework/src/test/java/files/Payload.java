package files;

public class Payload {
	
	public static String AddEmployee()
	{
		return "{\n" +
				"    \"name\": \"test\",\n" +
				"    \"salary\": \"123\",\n" +
				"    \"age\": \"23\"\n" +
				"}";
	}
	
	public static String CoffeeData() {
		return "{ \r\n"
				+ "    \"coffee\": {\r\n"
				+ "        \"region\": [\r\n"
				+ "            {\"id\":1,\"name\":\"John Doe\"},\r\n"
				+ "            {\"id\":2,\"name\":\"Don Joeh\"}\r\n"
				+ "        ],\r\n"
				+ "        \"country\": {\"id\":2,\"company\":\"ACME\"}\r\n"
				+ "    }, \r\n"
				+ "    \"brewing\": {\r\n"
				+ "        \"region\": [\r\n"
				+ "            {\"id\":1,\"name\":\"John Doe\"},\r\n"
				+ "            {\"id\":2,\"name\":\"Don Joeh\"}\r\n"
				+ "        ],\r\n"
				+ "        \"country\": {\"id\":2,\"company\":\"ACME\"}\r\n"
				+ "    }\r\n"
				+ "\r\n"
				+ "\r\n"
				+ "}";
		
	}
	
	public static String addbook()
	{
		return "{\r\n"
				+ "    \"name\": \"New Book API\",\r\n"
				+ "    \"isbn\": \"aaa\",\r\n"
				+ "    \"aisle\": \"111\",\r\n"
				+ "    \"author\": \"RRR\"\r\n"
				+ "}";
	}
	
	public static String LibraryApi()
	{
		return "{\r\n"
				+ "    \"name\": \"New Book API\",\r\n"
				+ "    \"isbn\": \"aaa\",\r\n"
				+ "    \"aisle\": \"111\",\r\n"
				+ "    \"author\": \"RRR\"\r\n"
				+ "}";
	}

}
