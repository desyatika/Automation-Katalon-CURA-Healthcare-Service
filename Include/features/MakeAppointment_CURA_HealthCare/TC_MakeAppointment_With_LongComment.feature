Feature: Make Appointment on CURA Healthcare Service
			User wants to make appointment
	
	
	Scenario Outline: Book appointment with valid inputs
		Given user navigates to the website
		When user clicks Make Appointment button
		Then user is redirected to Login page
		When user enters valid <username> and valid <password>
    And user clicks Login button on the Login page
    Then user is successfully logged in
    And user selects Facility dropdown
    And user check Apply for Hospital Readmission
    And user selects Medicaid program
    And user choose visit date
    And user enters a <comment>
    When user clicks Book Appointment button
    Then error message is displayed
    
    Examples: 
    |username|password 					|comment|
		|John Doe|ThisIsNotAPassword|aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaappppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppppyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyyxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzzz|