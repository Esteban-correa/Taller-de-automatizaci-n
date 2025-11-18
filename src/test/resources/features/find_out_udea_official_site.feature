#Author: Esteban
#language: en

  Feature: Find out la U de A official site
      As a Student i need to search to U de A site to access the official site

  Scenario: Search the  U de A Official page on Google search eng.
    Given I am in the Google page
    When I type u de a words on google search eng
    Then I can see the university's official page

