Feature: Ninza HRM Employee API CRUD Operations

Background:
  Given BaseURL is set

Scenario Outline: Create a new employee
  When I send POST request to create employee with "<designation>", "<dob>", "<email>", "<empName>", "<experience>", "<mobileNo>", "<project>", "<role>", and "<username>"
  Then the statuscode should be 201
  And employee "<empName>" should be visible in the system

  Examples:
    | designation | dob        | email                 | empName     | experience | mobileNo   | project | role       | username   |
    | dev         | 11/03/2000 | sam123@gmail.com      | Victor22    | 5          | 1234567899 | prj1238 | ROLE_ADMIN | victorr    |
    | test        | 12/04/2000 | ram123@gmail.com      | Dulciyaa19  | 4          | 4323474593 | prj7584 | ROLE_ADMIN | dulcy      |