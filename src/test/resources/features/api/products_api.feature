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

Scenario: Search products by a word
    When the user searches the products API for "top"
    Then the response code is 200
    And the list has at least one product
    And every product's name or category contains "top"

Scenario: Search without a search word
    When the user searches the products API without a search word
    Then the response code is 400
    And the message is "Bad request, search_product parameter is missing in POST request."

 Scenario: Request the products list with an unsupported method
     When the user requests all products with an unsupported method
    Then the response code is 405
    And the message is "This request method is not supported."