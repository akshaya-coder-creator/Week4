#Author: Akshuuu
Feature: POST operation on ninjaTask using POJO and Scenario Outline

  Scenario Outline: Creating multiple projects via POJO mapping
    Given Base URI is set for NinjaTask
    When User creates project with "<createdBy>" "<projectName>" "<status>" "<teamSize>"
    Then response status should be 201 for NinjaTask

    Examples: 
      | createdBy   | projectName  | status    | teamSize |
      | Akshu109    | Akshu_PA101  | Created   | 0        |
      | Aishu104    | Aishu_PA104  | Completed | 0        |
      | Deeps124    | Deeps_PA124  | Created   | 0        |
      | Aniee129    | Aniee_PA141  | Completed | 0        |
      | yuva133     | yuva_PA333   | Completed | 0        |