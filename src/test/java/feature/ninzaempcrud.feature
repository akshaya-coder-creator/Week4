Feature: Employee Controller CRUD Operations

  Background:
    Given the base URI for employee API is set
    And the request header content type is "application/json"

  @CreateEmployee
  Scenario Outline: Create a new employee
    Given the request body for creating employee with "<name>", "<designation>", "<email>", "<phone>"
    When the user sends a POST request to "/employees"
    Then the response status code should be 201
    And the response body should contain employee name "<name>"

    Examples:
      | name     | designation | email                  | phone      |
      | Akshaya  | Tester      | akshaya@test.com       | 9876543210 |
      | Ramya    | Developer   | ramya@test.com         | 9123456780 |

  @GetAllEmployees
  Scenario Outline: Get all employees
    When the user sends a GET request to "/employees"
    Then the response status code should be 200

    Examples:
      | dummy |
      | test  |

  @GetEmployeeById
  Scenario Outline: Get employee by ID
    When the user sends a GET request to "/employees/<id>"
    Then the response status code should be 200

    Examples:
      | id |
      | 1  |
      | 2  |

  @UpdateEmployee
  Scenario Outline: Update employee details
    Given the request body for updating employee with "<name>", "<designation>", "<email>", "<phone>"
    When the user sends a PUT request to "/employees/<id>"
    Then the response status code should be 200
    And the response body should contain employee name "<name>"

    Examples:
      | id | name         | designation | email                    | phone      |
      | 1  | Akshaya S    | Senior QA   | akshayas@test.com        | 9999999999 |
      | 2  | Ramya R      | Lead Dev    | ramyar@test.com          | 8888888888 |

  @DeleteEmployee
  Scenario Outline: Delete employee by ID
    When the user sends a DELETE request to "/employees/<id>"
    Then the response status code should be 200

    Examples:
      | id |
      | 1  |
      | 2  |