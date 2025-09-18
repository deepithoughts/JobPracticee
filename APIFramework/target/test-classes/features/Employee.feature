Feature: Employee Details

#Scenario: List all employees
#
#Given Get all Employee Details
#When user calls "api/v1/employees" with GET HTTP Request
#Then the API call got success with status code 200
#
#Scenario: Create an Employee in
#
#Given Create new Employee Detail
#When user calls "api/v1/create" with POST HTTP Request
#Then receive status code as 200

#  Scenario Outline: Checking random employees
#
#    Given Employee id to fetch it
#    When user calls "api/v1/employee/<id>" with GET API
#    Then receive status code as "<statuscode>"
#
#    Examples:
#    |id |statuscode|
#    |1  |200       |
#    |3  |200       |
#    |70 |200       |

  Scenario Outline: Get User Detail and check all the fields
    Given Get all User Details
  When user calls "users" to get all details
  Then the API call got success with status code 200
  And id is <id> name is "<name>" country is "<country>" company is "<company>"

    Examples:
    |id |name                   |country      |company                         |
    |1  |Kelley Prosacco        |Gabon        |Vandervort, Vandervort and Hoppe|
    |5  |Jaime Stokes           |Costa Rica   |Johnston Inc                    |
    |7  |Angel Lehner           |Brazil       |Schimmel - Towne                |
    |9  |Madge Bahringer        |South Africa |Kemmer - Pfannerstill           |






