
@tag
Feature: Add Book task from admin.
  I want to use this template for my feature file

 
  @tag1
  Scenario: Positive test of Add book task
    Given Login on <baseurl> with valid <username> and <password> and Accessid <accessid> 
    When On book admin page fill all the details of task.    
    Then Task created successfully message is displayes on the screen. 
    Then Add task group with equipment.
    Then Task Updated successfully message is displayes on the screen. 
    Then Schedule a group.
    When Add Question with schedule.
    Then Question added successfully message is displayes on the screen.
    Then Verify newly added task in the task list.
    
     Examples: 
     | baseurl                        | username  | password       | accessid  |
     | https://opssite.workpulse.com  | Nitisha   | QAtest123!      | 4444      |

     

   
      
