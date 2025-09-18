Feature: Get all products List

Scenario: Verify if all products list are listed

	Given To receive all user Product List
	When the user calls "GetProductListAPI" with GET Http request
	Then API call got success with status code 200
	
	
	