Feature: Swaglab feature
Scenario: swaglab functionality
Given user at swaglab landing page
Then verify user at swaglabpage by verifying logo

Scenario: adding product functionality
Given user at swaglab landing page
When  added the saucebackpack to cart
And   added the sauceboltTShirt to cart
And   clicking ont the cartcontainer
And   Clicking the checkout
Then  user should at the checkout page

Scenario: checkout functionality
Given user is at the checkout page
When  entering the firstname "champ"
And   entering the lastname "champ"
And   entering the postalcode "444444"
And   clicking the continue button

Scenario: checkout overview  functionality
Given user at the checkout overview page
Then Verifying the totalsum  49.66
When clicking on the finish button



