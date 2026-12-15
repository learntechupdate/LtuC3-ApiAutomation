Feature: Get Order Details

@Smoke
Scenario Outline: Test Get Order Details API for Given OrderNo
Given Order Details Get Api with required request headers
When I Hit Order Details Get API for "<orderNumber>"
Then Validate Order Details API response StatusCode is "<statusCode>"
And Validate in response body the status is "paid"
Examples:
|orderNumber|statusCode|
|1|200|