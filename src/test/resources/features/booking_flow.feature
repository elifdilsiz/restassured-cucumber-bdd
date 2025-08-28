Feature: Booking tests via API

  Background:
    Given I am authenticated as "admin" with password "password123"

  @smoke
  Scenario: Create → Update → Delete booking
    And I create a booking for "Elif" "Dilsiz" price 312 deposit true dates "2026-08-21" "2026-08-22" needs "Breakfast"
    When I update the booking to firstname "IsimGuncellendi" lastname "Dilsiz" price 150 deposit false dates "2025-10-01" "2025-10-03" needs "Tea"
    Then I delete the booking and it should be gone

  @outline
  Scenario Outline: Create booking with various params
    And I create a booking for "<first>" "<last>" price <price> deposit <deposit> dates "<in>" "<out>" needs "<needs>"
    Then I delete the booking and it should be gone
    Examples:
      | first | last   | price | deposit | in         | out        | needs         |
      | Elif  | Dilsiz | 321   | true    | 2025-09-01 | 2025-09-05 | Breakfast     |
      | Busra | Dilsiz   | 420   | false   | 2025-10-01 | 2025-10-03 | Late checkout |
