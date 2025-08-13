Feature: Login CURA Healthcare Service
			User wants to login CURA site
	
	Background: Open login page
		Given user navigates to the website
		When user clicks Login menu on the hamburger button
	
	@invalid
	Scenario: Login with all blank fields
    And user blank all the field
    And user clicks Login button on the Login page
    Then user fails to login
    
    
  @invalid
  Scenario Outline: Login with valid password and blank username
    And user leaves username blank and enter valid <password>
    And user clicks Login button on the Login page
    Then user fails to login 
    
    Examples: 
    |password 					|
		|ThisIsNotAPassword |
		
		
	@invalid
  Scenario Outline: Login with valid username and blank password
    And user enters valid <username> and leaves password blank
    And user clicks Login button on the Login page
    Then user fails to login 
    
    Examples: 
    |username	|
		|John Doe	|
		
		
	@invalid
  Scenario Outline: Login with invalid password and username
    And user enters invalid <username> and invalid <password>
    And user clicks Login button on the Login page
    Then user fails to login
    
    Examples: 
    |username|password|
		|Desy		 |xyz			|
  
  
  @invalid
  Scenario Outline: Login with invalid username and valid password
    And user enters invalid <username> and valid <password>
    And user clicks Login button on the Login page
    Then user fails to login
    
    Examples: 
    |username|password					|
		|Desy		 |ThisIsNotAPassword|
  
  
  @invalid
  Scenario Outline: Login with valid username and invalid password
    And user enters valid <username> and invalid <password>
    And user clicks Login button on the Login page
    Then user fails to login
    
    Examples: 
    |username|password|
		|John Doe|xyz			|

			
	@valid
  Scenario Outline: Login with all valid fields and valid credentials
    And user enters valid <username> and valid <password>
    And user clicks Login button on the Login page
    Then user is successfully logged in
    
    Examples: 
    |username|password 					|
		|John Doe|ThisIsNotAPassword|