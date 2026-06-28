Feature: Yoedu
  Background: Open Web Page
    Given I open web page

  Scenario Outline: Create Grade with full valid fields
    Then I login with "<username>" and "<password>"
    When I click the menu on the left side
    Then I click the menu item "Quản lý học viên"
    Then I click the menu item "Học viên"
    And I click the button create new student
    Then I enter student detail with number "<ParentNumBerPhone>", name "<ParentName>", password "<ParentPassword>", address "<ParentAddress>", email "<ParentEmail>", gender "<ParentGender>", relationship "<ParentRelationship>", diffrent relationship "<ParentDiffrentRelationship>", studentname "<StudentName>", studentcode "<StudentCode>",  studentbirthday "<StudentBirthday>", studentgender "<StudentGender>",studentPhoneNumber "<StudentPhoneNumber>", description "<description>", current school "<CurrentSchool>" , grade "<Grade>", note "<note>" and status "<status>" consultant "<consultant>", referrerPhone "<referrerPhone>"

    Examples:
      | username  | password     | ParentNumBerPhone | ParentName | ParentPassword | ParentAddress | ParentEmail      | ParentGender | ParentRelationship | ParentDiffrentRelationship | StudentName | StudentCode | StudentBirthday | StudentGender | StudentPhoneNumber | description       | CurrentSchool   | Grade     | note      | status          | consultant        | referrerPhone  |
      | admin     | admin@123    | 0918078822        | Phu huynh 1| matkhau123     | Ha noi        | tinikun@gmail.com| Nam           | Cha               | Không                      | John Doe    | tinikun002  | 21092004        | Nam           | 0918716822         | Test description  | Trường THCS ABC | Lớp 9     | Test note | Ngưng hoạt động | ADMIN             | 0908030099     |

  Scenario Outline: View Student detail
    Then I login with "<username>" and "<password>"
    When I click the menu on the left side
    Then I click the menu item "Quản lý học viên"
    Then I click the menu item "Học viên"
    And I click View on first student row

    Examples:
      | username | password  |
      | admin    | admin@123 |

  Scenario Outline: Cancel Delete
    Then I login with "<username>" and "<password>"
    When I click the menu on the left side
    Then I click the menu item "Quản lý học viên"
    Then I click the menu item "Học viên"
    And I click Delete on first student row
    And I click Close on delete student popup

    Examples:
      | username | password  |
      | admin    | admin@123 |

  Scenario Outline: Accept Delete
    Then I login with "<username>" and "<password>"
    When I click the menu on the left side
    Then I click the menu item "Quản lý học viên"
    Then I click the menu item "Học viên"
    And I click Delete on first student row
    And I click Confirm delete on delete student popup

    Examples:
      | username | password  |
      | admin    | admin@123 |

  Scenario Outline: Register for classes
    Then I login with "<username>" and "<password>"
    When I click the menu on the left side
    Then I click the menu item "Quản lý học viên"
    Then I click the menu item "Học viên"
    And I click View on first student row
#    And I click Register on first student row
    Then I fill form register with facility "<facility>", grade "<Grade>", subject "<Subject>"
    Examples:
      | username | password  | facility    | Grade     | Subject              | note      |
      | admin    | admin@123 | Thạch Lam   | Lớp 9     | Toán   | Test note |