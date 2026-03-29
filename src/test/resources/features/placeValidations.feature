Feature: Validating Place API's

  Scenario Outline: Verify if place is being Successfully added using AddPlaceAPI
    Given Add Place Payload with "<name>" "<language>" "<address>"
    When User calls "AddPlaceAPI" with Post http request
    Then The API call is with status code 200
    And "status" in response body is "OK"
    And "scope" in response body is "APP"

    Examples:
    | name  | language | address  |
    | Name1 | Kannada  | address1 |
    | Name2 | English  | address2 |
    | Name3 | Hindi    | address3 |