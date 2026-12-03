@ui @wip
Feature: Checkout
  As a shopper
  I want to review my order and pay for it
  So that I can buy the products in my cart


  @negative
  Scenario: Guest is asked to log in before checkout
    Given the user is on the products page
    And the user adds "Blue Top" to the cart
    When the user proceeds to checkout from the cart
    Then a popup asks the user to register or log in
    And the popup offers to continue on the cart

  @smoke
  Scenario: Order review matches the cart
    Given the user is on the login page
    And the user logs in with valid credentials
    And the user's cart is empty
    And the user is on the products page
    And the user adds "Blue Top" to the cart
    And the user adds "Men Tshirt" to the cart
    When the user proceeds to checkout from the cart
    Then the order review lists the same products, prices and quantities as the cart
    And the total amount equals the sum of the row totals

  @regression
  Scenario: Logged-in user places an order
    Given the user is on the login page
    And the user logs in with valid credentials
    And the user's cart is empty
    And the user is on the products page
    And the user adds "Blue Top" to the cart
    When the user proceeds to checkout from the cart
    And the user places the order
    And the user pays with the test card
    Then a message confirms the order was placed
    And the cart is empty after the order

  @negative
  Scenario: Checkout is not offered when the cart is empty
    Given the user is on the products page
    When the user opens the cart
    Then the cart shows the message "Cart is empty!"
    And there is no "Proceed To Checkout" button

  @negative
  Scenario: Order is not placed when payment fields are empty
    Given the user is on the login page
    And the user logs in with valid credentials
    And the user's cart is empty
    And the user is on the products page
    And the user adds "Blue Top" to the cart
    When the user proceeds to checkout from the cart
    And the user places the order
    When the user confirms payment without entering card details
    Then the payment page is still shown
    And the Name on Card field asks to be filled in
    And no order confirmation is shown
