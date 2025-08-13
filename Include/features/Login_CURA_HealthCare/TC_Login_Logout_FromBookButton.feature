Feature: Login CURA Healthcare Service
			User wants to login CURA site
			
		Scenario Outline: Login with all valid fields and credentials from Make Appointment button
			Given user navigates to the website
			When user clicks Make Appointment button
			Then user is redirected to Login page
			When user enters valid <username> and valid <password>
    	And user clicks Login button on the Login page
    	Then user is successfully logged in
    	When user clicks Logout menu on the hamburger button
    	Then user is redirected to the homepage
    	
    	
    	Examples: 
    	|username|password 					|
			|John Doe|ThisIsNotAPassword|
	