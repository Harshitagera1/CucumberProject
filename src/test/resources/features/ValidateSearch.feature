Feature: Search Zostel Property
Scenario: User searches city
         	Given user is on homepage
         	When user enters city "Manali"
         	And user selects check in
         	And user selects date range "18" and "25"
         	And user clicks search
         	Then results should be displayed
         	