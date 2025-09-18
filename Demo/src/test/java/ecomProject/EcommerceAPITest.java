package ecomProject;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.internal.RequestSpecificationImpl;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import junit.framework.Assert;

import static io.restassured.RestAssured.*;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import pojo.LoginRequest;
import pojo.LoginResponse;
import pojo.OrderDetail;
import pojo.Orders;

public class EcommerceAPITest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Login page and create a Token
		RequestSpecification req = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com/")
	              .setContentType(ContentType.JSON).build();

	      LoginRequest loginRequest = new LoginRequest();
	      loginRequest.setUserEmail("nagesh.deepikaa@gmail.com");
	      loginRequest.setUserPassword("Dhannu*12");

	      RequestSpecification reqLogin = given().relaxedHTTPSValidation().log().all().spec(req).body(loginRequest);
	      LoginResponse loginResponse =reqLogin.when().post("api/ecom/auth/login")
	              .then().log().all().extract().response().as(LoginResponse.class);
	      
	      System.out.println(loginResponse.getToken());
	      String token=loginResponse.getToken();
	      System.out.println(loginResponse.getUserId());
	      String UserId=loginResponse.getUserId();
	      
	      //AddProduct
	      RequestSpecification reqBaseAddProd= new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com/")
	    		  .addHeader("authorization", token).build();
	      
	      RequestSpecification reqAddProd =given().log().all().spec(reqBaseAddProd)
	    		  .param("productName", "qwerty")
	    		  .param("productAddedBy", "67f651f2fc76541aad26cbb3")
	    		  .param("productCategory", "fashion")
	    		  .param("productSubCategory", "shirts")
	    		  .param("productPrice", "11500")
	    		  .param("productDescription", "Addias Originals")
	    		  .param("productFor", "women")
	    		  .multiPart("productImage",new File("C://Users//nages//OneDrive//Desktop//bag.jpg"));
	     
	      
	      String addProductResponse = reqAddProd.when().post("api/ecom/product/add-product")
	    		  .then().log().all().extract().response().asString();
	     
	      JsonPath js = new JsonPath(addProductResponse);
	      String productID = js.get("productId");
	      System.out.println(productID);
	      
	      //Create Order
	      RequestSpecification reqBaseCreateOrder = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com/")
	    		  .addHeader("authorization", token).setContentType(ContentType.JSON).build();
	      
	      OrderDetail ordDet = new OrderDetail();
	      ordDet.setCountry("India");
	      ordDet.setProductOrderedId(productID);
	      
	      List<OrderDetail> orderdetailList = new ArrayList<OrderDetail>();
	      orderdetailList.add(ordDet);
	      
	      Orders ord = new Orders();
	      ord.setOrders(orderdetailList);
	      
	      RequestSpecification reqCreateOrder = given().log().all().spec(reqBaseCreateOrder).body(ord);
	      
	      String responseCreateOrder = reqCreateOrder.when().post("api/ecom/order/create-order")
	    		  .then().log().all().extract().response().asString();
	      System.out.println(responseCreateOrder);
	      
	      //Delete Product
	      RequestSpecification delBaseOrder = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com/")
	    		  .setContentType(ContentType.JSON).addHeader("Authorization", token).build();
	      
	      RequestSpecification reqdeleteOrder = given().log().all().spec(delBaseOrder).pathParam("productId", productID);
	      
	      String deleteProdResponse = reqdeleteOrder.when()
	    		  .delete("https://rahulshettyacademy.com/api/ecom/product/delete-product/{productId}")
	    		  .then().log().all().assertThat().statusCode(200).extract().response().asString();
	      
	      JsonPath js1=new JsonPath(deleteProdResponse);
	     // Assert.assertEquals("Product Deleted Successfully", js1.get("message"));
	    		  
	    		  
	    		  
	    		  
	    		  
	    		  
	    		  
	    		  
	    		  
	      
	      
	      
	      
	      
	      
	      
	      
	      
	      
	      
	      
	      
	   }

	
	}


