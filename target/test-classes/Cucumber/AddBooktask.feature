
@tag
Feature: Add Book task from admin.
  I want to use this template for my feature file

 Background: landed on Book admin page
 Given 
  @tag1
  Scenario: Positive test of Add book task
    Given logged in with valid credentials
    When Fill all the details of task
    And click on save button
 
    Then I verify the status 
    And check more outcomes

  @tag2
  Scenario Outline: Positive test of Add book task
    Given Logged in with <username> and <password> and <accessid>
    When I fill task name taskname and other details
    and click on save button
    Then I verify the status in step

    Examples: 
      | username  | password       | accessid  |
      | Nitisha   |     QAtest123# | 4444      |
      
