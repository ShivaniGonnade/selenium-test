Feature: Tickets booking 

Scenario Outline: Booking British Airlines from BA site 
Given  user navigate to British Airways website
When   user enter the details 
And click on find flight button
Then user will get navigates to pagetitle "British Airways - Flight Selection"
