Feature: Create order V2 testingPlayground

  @Smoke
  Scenario: Create Bulk orders POST API with jsonPayloadInput
    Given Create Bulk Orders POST API with required request headers and endpoint
    When I Hit Create Bulk Orders POST API with createBulkOrder json payload
    Then Validate in Response body Create Bulk Orders  POST API for StatusCode "<eStatusCode>"
    And Validate count is "<eCount>" and currency is "<eCurrency>"
    Examples:
      | eStatusCode | eCount | eCurrency |
      | 201         | 2      | USD       |