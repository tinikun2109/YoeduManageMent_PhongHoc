Feature: Yoedu
  Background: Open Web Page
    Given I open web page

  Scenario Outline: Create Grade with full valid fields
    Then I login with "<username>" and "<password>"
    When I click the menu on the left side
    Then I click the menu item "Dữ liệu nền"
    Then I click the menu item "Khối lớp"
    And I click the button create new grade
    Then I enter grade detail with code "<gradeCode>", name "<gradeName>", description "<description>" and status "<status>"


    Examples:
      | username  | password     | gradeCode | gradeName       | description    | status           |
      | admin     | admin@123    | 2109      | tinikun         | Test 1         | Ngưng hoạt động  |


  Scenario Outline: Create Grade validation
    Then I login with "<username>" and "<password>"
    When I click the menu on the left side
    Then I click the menu item "Dữ liệu nền"
    Then I click the menu item "Khối lớp"
    And I click the button create new grade
    Then I enter grade detail with code "<gradeCode>", name "<gradeName>", description "<description>" and status "<status>"
    And I verify error message "<expectedMessage>"

    Examples:
      | username | password  | gradeCode | gradeName              | description      | status          |expectedMessage    |
      | admin    | admin@123 |           |                        |                  |                 |Vui lòng nhập tên! |
      | admin    | admin@123 | T98       |                        | Test             | Hoạt động       |Vui lòng nhập tên  |
      | admin    | admin@123 | T1        | test duplicate         | Duplicate code   | Hoạt động       |Mã này bị trùng rồi|


  Scenario Outline: View Grade detail
    Then I login with "<username>" and "<password>"
    When I click the menu on the left side
    Then I click the menu item "Dữ liệu nền"
    Then I click the menu item "Khối lớp"
    And I click View on first grade row

    Examples:
      | username | password  |
      | admin    | admin@123 |

  Scenario Outline: Cancel Delete
    Then I login with "<username>" and "<password>"
    When I click the menu on the left side
    Then I click the menu item "Dữ liệu nền"
    Then I click the menu item "Khối lớp"
    And I click Delete on first grade row
    And I click Close on delete grade popup

    Examples:
      | username | password  |
      | admin    | admin@123 |


  Scenario Outline: Accept Delete
    Then I login with "<username>" and "<password>"
    When I click the menu on the left side
    Then I click the menu item "Dữ liệu nền"
    Then I click the menu item "Khối lớp"
    And I click Delete on first grade row
    And I click Confirm delete on delete grade popup

    Examples:
      | username | password  |
      | admin    | admin@123 |

  Scenario Outline: Search
    Then I login with "<username>" and "<password>"
    When I click the menu on the left side
    Then I click the menu item "Dữ liệu nền"
    Then I click the menu item "Khối lớp"
    And I enter keywords "<keywords>" in the search bar
    And I verify search result with keywords "<keywords>" is "<expectedResult>"

    Examples:
      | username | password  |keywords|expectedResult|
      | admin    | admin@123 |acb     |HAS_DATA      |
      | admin    | admin@123 |aAAAA   |NO_DATA      |