#Author:Akshuuu
Feature: POST operation on ninjaTask

Scenario Outline: Creating Project

Given Base URI is set for NinjaTask 
When User creates project with "<createdBy>" "<projectName>" "<status>" "<teamSize>" 
Then response status should be 201 for NinjaTask

Examples:
  |createdBy|projectName|status    |teamSize|
  |Akshu    |Akshu109   |Created   |0       |
  |Aishu    |Aishu104   |Completed |0       |
  |Deeps    |Deeps124   |Created   |0       |
  |Aniee    |Aniee141   |Completed |0       |
  |yuva     |yuva333    |Completed |0       |