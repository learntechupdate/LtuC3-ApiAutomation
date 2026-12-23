Feature: Create order testingPlayground


  @Smoke
  Scenario: Create Bulk orders POST API
    Given Create Bulk Orders POST API with required request headers withApikey and endpoint
    When I Hit Create Bulk Orders POST API with jsonPayloadFileName "ordersbulkpayload"
    Then Validate in Response body Create Bulk Orders  POST API for StatusCode "201" count is "2"
