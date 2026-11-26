Feature: User Account Queries
  As an identity administrator
  I want to query registered user accounts by identifier or email
  So that services can verify account existence and metadata reliably

  Scenario: Retrieve a registered user account by identifier
    Given a user account exists with id 15 and email "chef@dragonwok.pe"
    When querying user account by id 15
    Then the queried user account is returned with email "chef@dragonwok.pe"

  Scenario: Retrieve a registered user account by email
    Given a user account exists with id 15 and email "chef@dragonwok.pe"
    When querying user account by email "chef@dragonwok.pe"
    Then the queried user account is returned with email "chef@dragonwok.pe"

  Scenario: Return empty result when querying an unregistered email
    Given no account is registered under email "missing@dragonwok.pe"
    When querying user account by email "missing@dragonwok.pe"
    Then no user account is found in the query result
