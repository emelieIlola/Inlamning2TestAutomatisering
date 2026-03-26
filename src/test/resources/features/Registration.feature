Feature: Register a new user
  Users must be able to create an account in order to sign in to the website.
  This feature verifies both successful registrations and various invalid registration attempts.


  Scenario Outline: successful user registration
    Given the user are using "<browser>" as browser
    And the user is on the registration page
    When the user sign in date of birth "<birthDate>"
    And the user enters first name "<firstName>" and last name "<lastName>"
    And the user enters email "<email>" and confirms email "<confirmedEmail>"
    And the user enters password "<password>" and confirms password "<confirmedPassword>"
    And the user accepts all terms and conditions
    And the user clicks on "confirm and join"
    Then the user get the title "<registered>"

    Examples:
      | browser | birthDate  | firstName | lastName  | email          | confirmedEmail | password      | confirmedPassword | registered      |
      | chrome  | 06/09/1996 | Anna      | Andersson | anna@mail.com  | anna@mail.com  | losen123      | losen123          | GO TO MY LOCKER |
      | chrome  | 01/12/1954 | Per-Åke   | Hagsten   | pekka@mail.com | pekka@mail.com | 12-fgf-43-ER! | 12-fgf-43-ER!     | GO TO MY LOCKER |
      | firefox | 06/09/1996 | Anna      | Andersson | anna@mail.com  | anna@mail.com  | losen123      | losen123          | GO TO MY LOCKER |
      | firefox | 01/12/1954 | Per-Åke   | Hagsten   | pekka@mail.com | pekka@mail.com | 12-fgf-43-ER! | 12-fgf-43-ER!     | GO TO MY LOCKER |


  Scenario Outline: Registration with no last name
    Given the user are using "<browser>" as browser
    And the user is on the registration page
    When the user sign in date of birth "<birthDate>"
    And the user enters first name "<firstName>" and last name "<lastName>"
    And the user enters email "<email>" and confirms email "<confirmedEmail>"
    And the user enters password "<password>" and confirms password "<confirmedPassword>"
    And the user accepts all terms and conditions
    And the user clicks on "confirm and join"
    Then the user gets the warning for "<field>" with message "<text>"

    Examples:
      | browser | birthDate  | firstName | lastName | email          | confirmedEmail | password      | confirmedPassword | field    | text                  |
      | chrome  | 06/09/1996 | Anna      |          | anna@mail.com  | anna@mail.com  | losen123      | losen123          | lastname | Last Name is required |
      | chrome  | 01/12/1954 | Per-Åke   |          | pekka@mail.com | pekka@mail.com | 12-fgf-43-ER! | 12-fgf-43-ER!     | lastname | Last Name is required |
      | firefox | 06/09/1996 | Anna      |          | anna@mail.com  | anna@mail.com  | losen123      | losen123          | lastname | Last Name is required |
      | firefox | 01/12/1954 | Per-Åke   |          | pekka@mail.com | pekka@mail.com | 12-fgf-43-ER! | 12-fgf-43-ER!     | lastname | Last Name is required |

  Scenario Outline: Passwords not a match
    Given the user are using "<browser>" as browser
    And the user is on the registration page
    When the user sign in date of birth "<birthDate>"
    And the user enters first name "<firstName>" and last name "<lastName>"
    And the user enters email "<email>" and confirms email "<confirmedEmail>"
    And the user enters password "<password>" and confirms password "<confirmedPassword>"
    And the user accepts all terms and conditions
    And the user clicks on "confirm and join"
    Then the user gets the warning for "<field>" with message "<text>"

    Examples:
      | browser | birthDate  | firstName | lastName  | email          | confirmedEmail | password      | confirmedPassword | field    | text                   |
      | chrome  | 06/09/1996 | Anna      | Andersson | anna@mail.com  | anna@mail.com  | losen123      | losen1234         | password | Password did not match |
      | chrome  | 01/12/1954 | Per-Åke   | Hagsten   | pekka@mail.com | pekka@mail.com | 12-fgf-43-ER! | 12-FGf-43-ER!     | password | Password did not match |
      | firefox | 06/09/1996 | Anna      | Andersson | anna@mail.com  | anna@mail.com  | losen123      | losen1234         | password | Password did not match |
      | firefox | 01/12/1954 | Per-Åke   | Hagsten   | pekka@mail.com | pekka@mail.com | 12-fgf-43-ER! | 12-FGf-43-ER!     | password | Password did not match |


  Scenario Outline: terms and condition not approved
    Given the user are using "<browser>" as browser
    And the user is on the registration page
    When the user sign in date of birth "<birthDate>"
    And the user enters first name "<firstName>" and last name "<lastName>"
    And the user enters email "<email>" and confirms email "<confirmedEmail>"
    And the user enters password "<password>" and confirms password "<confirmedPassword>"
    And the user does not accepts all terms and conditions
    And the user clicks on "confirm and join"
    Then the user gets the warning for "<field>" with message "<text>"

    Examples:
      | browser | birthDate  | firstName | lastName  | email          | confirmedEmail | password      | confirmedPassword | field             | text                                                                      |
      | chrome  | 06/09/1996 | Anna      | Andersson | anna@mail.com  | anna@mail.com  | losen123      | losen123          | termsAndCondition | You must confirm that you have read and accepted our Terms and Conditions |
      | chrome  | 01/12/1954 | Per-Åke   | Hagsten   | pekka@mail.com | pekka@mail.com | 12-fgf-43-ER! | 12-fgf-43-ER!     | termsAndCondition | You must confirm that you have read and accepted our Terms and Conditions |
      | firefox | 06/09/1996 | Anna      | Andersson | anna@mail.com  | anna@mail.com  | losen123      | losen123          | termsAndCondition | You must confirm that you have read and accepted our Terms and Conditions |
      | firefox | 01/12/1954 | Per-Åke   | Hagsten   | pekka@mail.com | pekka@mail.com | 12-fgf-43-ER! | 12-fgf-43-ER!     | termsAndCondition | You must confirm that you have read and accepted our Terms and Conditions |

