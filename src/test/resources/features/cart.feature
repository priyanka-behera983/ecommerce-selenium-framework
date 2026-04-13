Feature: Cart and Checkout

Scenario: Add product and complete checkout
  Given user logs into application
  When user adds a product to cart
  And user goes to cart
  And user clicks checkout
  And user enters checkout details
  Then user completes the order