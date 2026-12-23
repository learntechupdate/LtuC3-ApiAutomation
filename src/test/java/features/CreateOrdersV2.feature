Feature: Create order testingPlayground

  @Smoke
  Scenario: Create Bulk orders POST API with jsonPayloadInput
    Given Create Bulk Orders POST API with required request headers and endpoint
    When I Hit Create Bulk Orders POST API with jsonPayload "<jsonPayloadInput>" file name
    Then Validate in Response body Create Bulk Orders  POST API for StatusCode "<eStatusCode>"
    and Validate count is "<eCount>" and currency is "<eCurrency>"
    Examples:
      | jsonPayloadInput  | eStatusCode | eCount | eCurrency |
      | ordersbulkpayload | 201         | 2      | USD       |