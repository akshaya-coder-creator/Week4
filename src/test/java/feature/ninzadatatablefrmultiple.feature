#Author akshuu

@multi
Feature:CRUD ops on multiple data table

Background:
Given Base URI is set for multiple data table

Scenario:Creating project with data table multiple data

 When I send POST request with project details
    | createdBy |  projectName  | status   |teamSize  |
    | Abitha    | Proj101       | Created  | 0        |
    | Aishuu    | Proj102       | Completed| 0        |
    | deepika   | Proj103       | Created  | 0        |
    | Akshaya   | Proj104       | Completed| 0        |
  Then response status code should be 201 for data multi