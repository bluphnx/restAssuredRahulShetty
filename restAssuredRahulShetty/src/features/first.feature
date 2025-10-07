Feature: Google Maps clore API test

Scenario: verify if place is successfully added using AddPlaceApi
Given A add place payload in the request
When user calls AddPlaceApi with POST http request
Then the API call got success with status code as 200
And the response body contains status as OK
