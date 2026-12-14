@api
Feature: Products API
    As a shopper
    I want to see and shop's products
    so that I can choose what to buy

Scenario: Get all products
    When the user requests all products
    Then the response code is 200
    And the list has at least one product
    And every product has a name and price