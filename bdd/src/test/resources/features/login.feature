@login @parabank
Feature: ParaBank login
  As a ParaBank customer
  I want to log in with my credentials
  So that I can access my account overview

  @smoke
  Scenario: Valid customer can log in
    Given I am on the ParaBank home page
    When I log in with valid credentials
    Then I should see the accounts overview page

  @negative
  Scenario Outline: Invalid login attempts show an error
    Given I am on the ParaBank home page
    When I log in with username "<username>" and password "<password>"
    Then I should see a login error message

    Examples:
      | username              | password          |
      | invalid_user_1        | bad_password_1    |
      | not_a_real_customer   | Password123       |
      | capstone_wrong_user   | capstone_wrong_pw |
