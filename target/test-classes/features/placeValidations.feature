Feature: Validating Place API's

@AddPlace
Scenario Outline: Verify if place is being successfully added using Add Place API

	Given Add Place Payload with "<name>" "<language>" "<address>"
	When user calls "AddPlaceAPI" with "Post" http request
	Then API call is success with status code 200
	And "status" in response body is "OK"
	And "scope" in response body is "APP"
	And verify place_id created maps to "<name>" using "GetPlaceAPI"
	
Examples:
|name|language|address|
|Frontline house|French-IN|California|	
#|Golden house|German|Berlin|

Scenario: Verify if Delete pPlace functionality is working

    Given DeletePlace Payload
    When user calls "DeletePlaceAPI" with "POST" http request
    Then API call is success with status code 200
     And "status" in response body is "OK"